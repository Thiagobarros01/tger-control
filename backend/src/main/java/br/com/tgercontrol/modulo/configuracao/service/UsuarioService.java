package br.com.tgercontrol.modulo.configuracao.service;

import br.com.tgercontrol.infra.excecao.ExcecaoNegocio;
import br.com.tgercontrol.infra.excecao.RecursoNaoEncontradoException;
import br.com.tgercontrol.infra.security.UsuarioLogadoService;
import br.com.tgercontrol.modulo.configuracao.dto.UsuarioAtualizacaoRequest;
import br.com.tgercontrol.modulo.configuracao.dto.UsuarioCriacaoRequest;
import br.com.tgercontrol.modulo.configuracao.dto.UsuarioResposta;
import br.com.tgercontrol.modulo.configuracao.entity.Papel;
import br.com.tgercontrol.modulo.configuracao.entity.Usuario;
import br.com.tgercontrol.modulo.configuracao.repository.UsuarioRepository;
import java.util.List;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageImpl;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private static final Logger log = LoggerFactory.getLogger(UsuarioService.class);

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final UsuarioLogadoService usuarioLogadoService;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder, UsuarioLogadoService usuarioLogadoService) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.usuarioLogadoService = usuarioLogadoService;
    }

    public Page<UsuarioResposta> listar(Pageable pageable) {
        Usuario logado = usuarioLogadoService.obterUsuarioLogado();

        if (logado.getRoles().contains(Papel.ADMIN)) {
            return usuarioRepository.findAll(pageable).map(this::toResposta);
        }

        List<Usuario> filtrados;
        if (logado.getRoles().contains(Papel.GESTOR)) {
            filtrados = usuarioRepository.findAll().stream()
                .filter(usuario -> podeGestorVisualizar(usuario, logado))
                .toList();
        } else {
            filtrados = usuarioRepository.findAll().stream()
                .filter(usuario -> usuario.getId().equals(logado.getId()))
                .toList();
        }

        List<UsuarioResposta> resposta = filtrados.stream().map(this::toResposta).toList();
        int inicio = (int) pageable.getOffset();
        int fim = Math.min(inicio + pageable.getPageSize(), resposta.size());
        List<UsuarioResposta> pagina = inicio > fim ? List.of() : resposta.subList(inicio, fim);

        return new PageImpl<>(pagina, pageable, resposta.size());
    }

    public UsuarioResposta buscarPorId(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
            .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado"));
        validarAcesso(usuario);
        return toResposta(usuario);
    }

    public UsuarioResposta criar(UsuarioCriacaoRequest request) {
        if (usuarioRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new ExcecaoNegocio("Já existe usuário com este e-mail");
        }
        Usuario usuario = new Usuario();
        aplicarDadosCriacao(usuario, request);
        usuario = usuarioRepository.save(usuario);

        log.info("Usuario criado id={} email={}", usuario.getId(), usuario.getEmail());
        return toResposta(usuario);
    }

    public UsuarioResposta atualizar(Long id, UsuarioAtualizacaoRequest request) {
        Usuario usuario = usuarioRepository.findById(id)
            .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado"));

        validarAcesso(usuario);
        final Long usuarioId = usuario.getId();
        usuarioRepository.findByEmail(request.getEmail())
            .filter(encontrado -> !encontrado.getId().equals(usuarioId))
            .ifPresent(encontrado -> { throw new ExcecaoNegocio("Já existe usuário com este e-mail"); });
        aplicarDadosAtualizacao(usuario, request);
        usuario = usuarioRepository.save(usuario);

        log.info("Usuario atualizado id={} email={}", usuario.getId(), usuario.getEmail());
        return toResposta(usuario);
    }

    public void excluir(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
            .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado"));

        Usuario logado = usuarioLogadoService.obterUsuarioLogado();
        if (!logado.getRoles().contains(Papel.ADMIN)) {
            throw new ExcecaoNegocio("Apenas ADMIN pode excluir usuários");
        }

        usuarioRepository.delete(usuario);
        log.info("Usuario excluido id={} email={}", usuario.getId(), usuario.getEmail());
    }

    private void validarAcesso(Usuario alvo) {
        Usuario logado = usuarioLogadoService.obterUsuarioLogado();

        if (logado.getRoles().contains(Papel.ADMIN)) {
            return;
        }

        if (logado.getRoles().contains(Papel.GESTOR)) {
            if (podeGestorVisualizar(alvo, logado)) {
                return;
            }
            throw new ExcecaoNegocio("Gestor não pode acessar este usuário");
        }

        if (!alvo.getId().equals(logado.getId())) {
            throw new ExcecaoNegocio("Operador/Vendedor só pode acessar o próprio usuário");
        }
    }

    private boolean podeGestorVisualizar(Usuario alvo, Usuario logado) {
        if (alvo.getId().equals(logado.getId())) {
            return true;
        }
        Set<Papel> rolesAlvo = alvo.getRoles();
        return rolesAlvo.contains(Papel.OPERADOR) || rolesAlvo.contains(Papel.VENDEDOR);
    }

    private void aplicarDadosCriacao(Usuario usuario, UsuarioCriacaoRequest request) {
        usuario.setNome(request.getNome());
        usuario.setRg(request.getRg());
        usuario.setCpf(request.getCpf());
        usuario.setEndereco(request.getEndereco());
        usuario.setCep(request.getCep());
        usuario.setCidade(request.getCidade());
        usuario.setUf(request.getUf());
        usuario.setEmail(request.getEmail());
        usuario.setSenha(passwordEncoder.encode(request.getSenha()));
        usuario.setAtivo(request.isAtivo());
        usuario.setRoles(request.getRoles());
    }

    private void aplicarDadosAtualizacao(Usuario usuario, UsuarioAtualizacaoRequest request) {
        usuario.setNome(request.getNome());
        usuario.setRg(request.getRg());
        usuario.setCpf(request.getCpf());
        usuario.setEndereco(request.getEndereco());
        usuario.setCep(request.getCep());
        usuario.setCidade(request.getCidade());
        usuario.setUf(request.getUf());
        usuario.setEmail(request.getEmail());
        if (request.getSenha() != null && !request.getSenha().isBlank()) {
            usuario.setSenha(passwordEncoder.encode(request.getSenha()));
        }
        usuario.setAtivo(request.isAtivo());
        if (request.getRoles() != null && !request.getRoles().isEmpty()) {
            usuario.setRoles(request.getRoles());
        }
    }

    private UsuarioResposta toResposta(Usuario usuario) {
        return UsuarioResposta.builder()
            .id(usuario.getId())
            .nome(usuario.getNome())
            .rg(usuario.getRg())
            .cpf(usuario.getCpf())
            .endereco(usuario.getEndereco())
            .cep(usuario.getCep())
            .cidade(usuario.getCidade())
            .uf(usuario.getUf())
            .email(usuario.getEmail())
            .ativo(usuario.isAtivo())
            .roles(usuario.getRoles())
            .dataCriacao(usuario.getDataCriacao())
            .dataAtualizacao(usuario.getDataAtualizacao())
            .usuarioCriacao(usuario.getUsuarioCriacao())
            .usuarioAtualizacao(usuario.getUsuarioAtualizacao())
            .build();
    }
}
