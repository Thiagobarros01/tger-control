package br.com.tgercontrol.modulo.ti.service;

import br.com.tgercontrol.infra.excecao.ExcecaoNegocio;
import br.com.tgercontrol.infra.excecao.RecursoNaoEncontradoException;
import br.com.tgercontrol.infra.security.UsuarioLogadoService;
import br.com.tgercontrol.modulo.configuracao.entity.Papel;
import br.com.tgercontrol.modulo.configuracao.entity.Usuario;
import br.com.tgercontrol.modulo.configuracao.repository.UsuarioRepository;
import br.com.tgercontrol.modulo.ti.dto.ContratoTermoFiltro;
import br.com.tgercontrol.modulo.ti.dto.ContratoTermoRequest;
import br.com.tgercontrol.modulo.ti.dto.ContratoTermoResposta;
import br.com.tgercontrol.modulo.ti.entity.ContratoTermo;
import br.com.tgercontrol.modulo.ti.entity.Equipamento;
import br.com.tgercontrol.modulo.ti.repository.ContratoTermoRepository;
import br.com.tgercontrol.modulo.ti.repository.EquipamentoRepository;
import br.com.tgercontrol.modulo.ti.specification.ContratoTermoSpecification;
import java.util.List;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ContratoTermoService {

    private static final Logger log = LoggerFactory.getLogger(ContratoTermoService.class);

    private final ContratoTermoRepository contratoTermoRepository;
    private final EquipamentoRepository equipamentoRepository;
    private final UsuarioRepository usuarioRepository;
    private final UsuarioLogadoService usuarioLogadoService;

    public ContratoTermoService(ContratoTermoRepository contratoTermoRepository, EquipamentoRepository equipamentoRepository,
                                UsuarioRepository usuarioRepository, UsuarioLogadoService usuarioLogadoService) {
        this.contratoTermoRepository = contratoTermoRepository;
        this.equipamentoRepository = equipamentoRepository;
        this.usuarioRepository = usuarioRepository;
        this.usuarioLogadoService = usuarioLogadoService;
    }

    public Page<ContratoTermoResposta> listar(ContratoTermoFiltro filtro, Pageable pageable) {
        Usuario logado = usuarioLogadoService.obterUsuarioLogado();
        List<Long> responsaveisPermitidos = obterResponsaveisPermitidos(logado);

        return contratoTermoRepository.findAll(ContratoTermoSpecification.comFiltro(filtro, responsaveisPermitidos), pageable)
            .map(this::toResposta);
    }

    public ContratoTermoResposta buscarPorId(Long id) {
        ContratoTermo contrato = contratoTermoRepository.findById(id)
            .orElseThrow(() -> new RecursoNaoEncontradoException("Contrato/Termo não encontrado"));

        validarAcessoResponsavel(contrato.getResponsavel());
        return toResposta(contrato);
    }

    public ContratoTermoResposta criar(ContratoTermoRequest request) {
        ContratoTermo contrato = new ContratoTermo();
        aplicarDados(contrato, request);
        contrato = contratoTermoRepository.save(contrato);

        log.info("Contrato/Termo criado id={} tipo={}", contrato.getId(), contrato.getTipoTermo());
        return toResposta(contrato);
    }

    public ContratoTermoResposta atualizar(Long id, ContratoTermoRequest request) {
        ContratoTermo contrato = contratoTermoRepository.findById(id)
            .orElseThrow(() -> new RecursoNaoEncontradoException("Contrato/Termo não encontrado"));

        validarAcessoResponsavel(contrato.getResponsavel());
        aplicarDados(contrato, request);
        contrato = contratoTermoRepository.save(contrato);

        log.info("Contrato/Termo atualizado id={} tipo={}", contrato.getId(), contrato.getTipoTermo());
        return toResposta(contrato);
    }

    public void excluir(Long id) {
        ContratoTermo contrato = contratoTermoRepository.findById(id)
            .orElseThrow(() -> new RecursoNaoEncontradoException("Contrato/Termo não encontrado"));

        validarAcessoResponsavel(contrato.getResponsavel());
        contratoTermoRepository.delete(contrato);
        log.info("Contrato/Termo excluido id={} tipo={}", contrato.getId(), contrato.getTipoTermo());
    }

    private void aplicarDados(ContratoTermo contrato, ContratoTermoRequest request) {
        contrato.setTipoTermo(request.getTipoTermo());
        contrato.setStatus(request.getStatus());
        contrato.setDataInicio(request.getDataInicio());
        contrato.setDataFim(request.getDataFim());

        Usuario responsavel = usuarioRepository.findById(request.getResponsavelId())
            .orElseThrow(() -> new RecursoNaoEncontradoException("Responsável não encontrado"));
        validarAcessoResponsavel(responsavel);
        contrato.setResponsavel(responsavel);

        Equipamento equipamento = equipamentoRepository.findById(request.getEquipamentoId())
            .orElseThrow(() -> new RecursoNaoEncontradoException("Equipamento não encontrado"));
        contrato.setEquipamento(equipamento);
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

    private ContratoTermoResposta toResposta(ContratoTermo contrato) {
        return ContratoTermoResposta.builder()
            .id(contrato.getId())
            .tipoTermo(contrato.getTipoTermo())
            .responsavelId(contrato.getResponsavel() != null ? contrato.getResponsavel().getId() : null)
            .responsavelNome(contrato.getResponsavel() != null ? contrato.getResponsavel().getNome() : null)
            .equipamentoId(contrato.getEquipamento() != null ? contrato.getEquipamento().getId() : null)
            .equipamentoDescricao(contrato.getEquipamento() != null ? contrato.getEquipamento().getDescricao() : null)
            .status(contrato.getStatus())
            .dataInicio(contrato.getDataInicio())
            .dataFim(contrato.getDataFim())
            .dataCriacao(contrato.getDataCriacao())
            .dataAtualizacao(contrato.getDataAtualizacao())
            .usuarioCriacao(contrato.getUsuarioCriacao())
            .usuarioAtualizacao(contrato.getUsuarioAtualizacao())
            .build();
    }
}
