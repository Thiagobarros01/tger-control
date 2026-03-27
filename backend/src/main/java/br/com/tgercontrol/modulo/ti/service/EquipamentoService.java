package br.com.tgercontrol.modulo.ti.service;

import br.com.tgercontrol.infra.excecao.ExcecaoNegocio;
import br.com.tgercontrol.infra.excecao.RecursoNaoEncontradoException;
import br.com.tgercontrol.infra.security.UsuarioLogadoService;
import br.com.tgercontrol.modulo.configuracao.entity.Papel;
import br.com.tgercontrol.modulo.configuracao.entity.Usuario;
import br.com.tgercontrol.modulo.configuracao.repository.UsuarioRepository;
import br.com.tgercontrol.modulo.ti.dto.EquipamentoFiltro;
import br.com.tgercontrol.modulo.ti.dto.EquipamentoRequest;
import br.com.tgercontrol.modulo.ti.dto.EquipamentoResposta;
import br.com.tgercontrol.modulo.ti.entity.Equipamento;
import br.com.tgercontrol.modulo.ti.repository.EquipamentoRepository;
import br.com.tgercontrol.modulo.ti.specification.EquipamentoSpecification;
import java.util.List;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class EquipamentoService {

    private static final Logger log = LoggerFactory.getLogger(EquipamentoService.class);

    private final EquipamentoRepository equipamentoRepository;
    private final UsuarioRepository usuarioRepository;
    private final UsuarioLogadoService usuarioLogadoService;

    public EquipamentoService(EquipamentoRepository equipamentoRepository, UsuarioRepository usuarioRepository, UsuarioLogadoService usuarioLogadoService) {
        this.equipamentoRepository = equipamentoRepository;
        this.usuarioRepository = usuarioRepository;
        this.usuarioLogadoService = usuarioLogadoService;
    }

    public Page<EquipamentoResposta> listar(EquipamentoFiltro filtro, Pageable pageable) {
        Usuario logado = usuarioLogadoService.obterUsuarioLogado();
        List<Long> responsaveisPermitidos = obterResponsaveisPermitidos(logado);

        return equipamentoRepository.findAll(EquipamentoSpecification.comFiltro(filtro, responsaveisPermitidos), pageable)
            .map(this::toResposta);
    }

    public EquipamentoResposta buscarPorId(Long id) {
        Equipamento equipamento = equipamentoRepository.findById(id)
            .orElseThrow(() -> new RecursoNaoEncontradoException("Equipamento não encontrado"));

        validarAcessoResponsavel(equipamento.getResponsavel());
        return toResposta(equipamento);
    }

    public EquipamentoResposta criar(EquipamentoRequest request) {
        Equipamento equipamento = new Equipamento();
        aplicarDadosCriacao(equipamento, request);
        equipamento = equipamentoRepository.save(equipamento);

        log.info("Equipamento criado id={} descricao={}", equipamento.getId(), equipamento.getDescricao());
        return toResposta(equipamento);
    }

    public EquipamentoResposta atualizar(Long id, EquipamentoRequest request) {
        Equipamento equipamento = equipamentoRepository.findById(id)
            .orElseThrow(() -> new RecursoNaoEncontradoException("Equipamento não encontrado"));

        validarAcessoResponsavel(equipamento.getResponsavel());
        aplicarDadosAtualizacao(equipamento, request);
        equipamento = equipamentoRepository.save(equipamento);

        log.info("Equipamento atualizado id={} descricao={}", equipamento.getId(), equipamento.getDescricao());
        return toResposta(equipamento);
    }

    public void excluir(Long id) {
        Equipamento equipamento = equipamentoRepository.findById(id)
            .orElseThrow(() -> new RecursoNaoEncontradoException("Equipamento não encontrado"));

        validarAcessoResponsavel(equipamento.getResponsavel());
        equipamentoRepository.delete(equipamento);
        log.info("Equipamento excluido id={} descricao={}", equipamento.getId(), equipamento.getDescricao());
    }

    private void aplicarDadosCriacao(Equipamento equipamento, EquipamentoRequest request) {
        equipamento.setDescricao(request.getDescricao());
        equipamento.setTipoEquipamento(request.getTipoEquipamento());
        equipamento.setSetor(request.getSetor());
        equipamento.setIp(request.getIp());
        equipamento.setAtivo(request.isAtivo());
        equipamento.setTerceirizado(request.isTerceirizado());
        equipamento.setImei(request.getImei());
        equipamento.setRam(request.getRam());
        equipamento.setMemoriaInterna(request.getMemoriaInterna());
        equipamento.setAdicionais(request.getAdicionais());
        equipamento.setStatus(request.getStatus());
        equipamento.setValor(request.getValor());

        Long responsavelId = request.getResponsavelId();
        if (responsavelId == null) {
            responsavelId = usuarioLogadoService.obterUsuarioLogado().getId();
        }

        Usuario responsavel = usuarioRepository.findById(responsavelId)
            .orElseThrow(() -> new RecursoNaoEncontradoException("Responsável não encontrado"));
        validarAcessoResponsavel(responsavel);
        equipamento.setResponsavel(responsavel);
    }

    private void aplicarDadosAtualizacao(Equipamento equipamento, EquipamentoRequest request) {
        equipamento.setDescricao(request.getDescricao());
        equipamento.setTipoEquipamento(request.getTipoEquipamento());
        equipamento.setSetor(request.getSetor());
        equipamento.setIp(request.getIp());
        equipamento.setAtivo(request.isAtivo());
        equipamento.setTerceirizado(request.isTerceirizado());
        equipamento.setImei(request.getImei());
        equipamento.setRam(request.getRam());
        equipamento.setMemoriaInterna(request.getMemoriaInterna());
        equipamento.setAdicionais(request.getAdicionais());
        equipamento.setStatus(request.getStatus());
        equipamento.setValor(request.getValor());

        if (request.getResponsavelId() != null) {
            Usuario responsavel = usuarioRepository.findById(request.getResponsavelId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Responsável não encontrado"));
            validarAcessoResponsavel(responsavel);
            equipamento.setResponsavel(responsavel);
        }
    }

    private void validarAcessoResponsavel(Usuario responsavel) {
        Usuario logado = usuarioLogadoService.obterUsuarioLogado();

        if (logado.getRoles().contains(Papel.ADMIN)) {
            return;
        }

        if (logado.getRoles().contains(Papel.GESTOR)) {
            if (responsavel != null && (responsavel.getId().equals(logado.getId()) ||
                responsavel.getRoles().contains(Papel.OPERADOR) || responsavel.getRoles().contains(Papel.VENDEDOR))) {
                return;
            }
            throw new ExcecaoNegocio("Gestor não pode acessar este registro");
        }

        if (responsavel == null || !responsavel.getId().equals(logado.getId())) {
            throw new ExcecaoNegocio("Operador/Vendedor só pode acessar os próprios registros");
        }
    }

    private List<Long> obterResponsaveisPermitidos(Usuario logado) {
        if (logado.getRoles().contains(Papel.ADMIN)) {
            return null;
        }

        if (logado.getRoles().contains(Papel.GESTOR)) {
            List<Long> ids = usuarioRepository.findDistinctByRolesIn(Set.of(Papel.OPERADOR, Papel.VENDEDOR))
                .stream().map(Usuario::getId).toList();
            return ids.contains(logado.getId()) ? ids : adicionar(logado.getId(), ids);
        }

        return List.of(logado.getId());
    }

    private List<Long> adicionar(Long id, List<Long> ids) {
        if (ids.contains(id)) {
            return ids;
        }
        List<Long> copia = new java.util.ArrayList<>(ids);
        copia.add(id);
        return copia;
    }

    private EquipamentoResposta toResposta(Equipamento equipamento) {
        return EquipamentoResposta.builder()
            .id(equipamento.getId())
            .descricao(equipamento.getDescricao())
            .tipoEquipamento(equipamento.getTipoEquipamento())
            .setor(equipamento.getSetor())
            .responsavelId(equipamento.getResponsavel() != null ? equipamento.getResponsavel().getId() : null)
            .responsavelNome(equipamento.getResponsavel() != null ? equipamento.getResponsavel().getNome() : null)
            .ip(equipamento.getIp())
            .ativo(equipamento.isAtivo())
            .terceirizado(equipamento.isTerceirizado())
            .imei(equipamento.getImei())
            .ram(equipamento.getRam())
            .memoriaInterna(equipamento.getMemoriaInterna())
            .adicionais(equipamento.getAdicionais())
            .status(equipamento.getStatus())
            .valor(equipamento.getValor())
            .dataCriacao(equipamento.getDataCriacao())
            .dataAtualizacao(equipamento.getDataAtualizacao())
            .usuarioCriacao(equipamento.getUsuarioCriacao())
            .usuarioAtualizacao(equipamento.getUsuarioAtualizacao())
            .build();
    }
}
