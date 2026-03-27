package br.com.tgercontrol.modulo.configuracao.service;

import br.com.tgercontrol.infra.excecao.RecursoNaoEncontradoException;
import br.com.tgercontrol.modulo.configuracao.dto.EmpresaRequest;
import br.com.tgercontrol.modulo.configuracao.dto.EmpresaResposta;
import br.com.tgercontrol.modulo.configuracao.entity.Empresa;
import br.com.tgercontrol.modulo.configuracao.repository.EmpresaRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class EmpresaService {

    private static final Logger log = LoggerFactory.getLogger(EmpresaService.class);

    private final EmpresaRepository empresaRepository;

    public EmpresaService(EmpresaRepository empresaRepository) {
        this.empresaRepository = empresaRepository;
    }

    public Page<EmpresaResposta> listar(Pageable pageable) {
        return empresaRepository.findAll(pageable).map(this::toResposta);
    }

    public EmpresaResposta buscarPorId(Long id) {
        Empresa empresa = empresaRepository.findById(id)
            .orElseThrow(() -> new RecursoNaoEncontradoException("Empresa não encontrada"));
        return toResposta(empresa);
    }

    public EmpresaResposta criar(EmpresaRequest request) {
        Empresa empresa = new Empresa();
        empresa.setDescricao(request.getDescricao());
        empresa.setCnpj(request.getCnpj());
        empresa = empresaRepository.save(empresa);

        log.info("Empresa criada id={} cnpj={}", empresa.getId(), empresa.getCnpj());
        return toResposta(empresa);
    }

    public EmpresaResposta atualizar(Long id, EmpresaRequest request) {
        Empresa empresa = empresaRepository.findById(id)
            .orElseThrow(() -> new RecursoNaoEncontradoException("Empresa não encontrada"));
        empresa.setDescricao(request.getDescricao());
        empresa.setCnpj(request.getCnpj());
        empresa = empresaRepository.save(empresa);

        log.info("Empresa atualizada id={} cnpj={}", empresa.getId(), empresa.getCnpj());
        return toResposta(empresa);
    }

    public void excluir(Long id) {
        Empresa empresa = empresaRepository.findById(id)
            .orElseThrow(() -> new RecursoNaoEncontradoException("Empresa não encontrada"));
        empresaRepository.delete(empresa);
        log.info("Empresa excluida id={} cnpj={}", empresa.getId(), empresa.getCnpj());
    }

    private EmpresaResposta toResposta(Empresa empresa) {
        return EmpresaResposta.builder()
            .id(empresa.getId())
            .descricao(empresa.getDescricao())
            .cnpj(empresa.getCnpj())
            .dataCriacao(empresa.getDataCriacao())
            .dataAtualizacao(empresa.getDataAtualizacao())
            .usuarioCriacao(empresa.getUsuarioCriacao())
            .usuarioAtualizacao(empresa.getUsuarioAtualizacao())
            .build();
    }
}
