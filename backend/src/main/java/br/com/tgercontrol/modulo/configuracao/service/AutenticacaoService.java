package br.com.tgercontrol.modulo.configuracao.service;

import br.com.tgercontrol.infra.security.JwtPropriedades;
import br.com.tgercontrol.infra.security.JwtService;
import br.com.tgercontrol.modulo.configuracao.dto.AutenticacaoRequest;
import br.com.tgercontrol.modulo.configuracao.dto.AutenticacaoResposta;
import br.com.tgercontrol.modulo.configuracao.repository.UsuarioRepository;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Set;
import java.util.stream.Collectors;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
public class AutenticacaoService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final JwtPropriedades jwtPropriedades;
    private final UsuarioRepository usuarioRepository;

    public AutenticacaoService(AuthenticationManager authenticationManager, JwtService jwtService, JwtPropriedades jwtPropriedades, UsuarioRepository usuarioRepository) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.jwtPropriedades = jwtPropriedades;
        this.usuarioRepository = usuarioRepository;
    }

    public AutenticacaoResposta autenticar(AutenticacaoRequest request) {
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(request.getEmail(), request.getSenha())
        );

        String email = authentication.getName();
        var usuario = usuarioRepository.findByEmail(email).orElseThrow();
        Set<String> roles = usuario.getRoles().stream().map(Enum::name).collect(Collectors.toSet());

        String token = jwtService.gerarToken(email, roles.stream().toList());
        OffsetDateTime expiracao = OffsetDateTime.now(ZoneOffset.UTC).plusMinutes(jwtPropriedades.getExpiracaoEmMinutos());

        return AutenticacaoResposta.builder()
            .token(token)
            .expiracao(expiracao)
            .usuarioId(usuario.getId())
            .email(usuario.getEmail())
            .roles(roles)
            .build();
    }
}
