package br.com.tgercontrol.infra.security;

import br.com.tgercontrol.infra.excecao.ExcecaoNegocio;
import br.com.tgercontrol.modulo.configuracao.entity.Papel;
import br.com.tgercontrol.modulo.configuracao.entity.Usuario;
import br.com.tgercontrol.modulo.configuracao.repository.UsuarioRepository;
import java.util.Set;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioLogadoService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioLogadoService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario obterUsuarioLogado() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new ExcecaoNegocio("Usuário não autenticado");
        }
        String email = authentication.getName();
        return usuarioRepository.findByEmail(email)
            .orElseThrow(() -> new ExcecaoNegocio("Usuário autenticado não encontrado"));
    }

    public boolean possuiAlgumPapel(Set<Papel> papels) {
        Usuario usuario = obterUsuarioLogado();
        return usuario.getRoles().stream().anyMatch(papels::contains);
    }

    public boolean possuiPapel(Papel papel) {
        Usuario usuario = obterUsuarioLogado();
        return usuario.getRoles().contains(papel);
    }
}
