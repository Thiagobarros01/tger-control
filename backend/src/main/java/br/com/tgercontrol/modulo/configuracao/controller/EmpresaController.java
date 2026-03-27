package br.com.tgercontrol.modulo.configuracao.controller;

import br.com.tgercontrol.modulo.configuracao.dto.EmpresaRequest;
import br.com.tgercontrol.modulo.configuracao.dto.EmpresaResposta;
import br.com.tgercontrol.modulo.configuracao.service.EmpresaService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/configuracao/empresas")
@PreAuthorize("hasRole('ADMIN') or hasRole('GESTOR')")
public class EmpresaController {

    private final EmpresaService empresaService;

    public EmpresaController(EmpresaService empresaService) {
        this.empresaService = empresaService;
    }

    @GetMapping
    public ResponseEntity<Page<EmpresaResposta>> listar(@PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(empresaService.listar(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmpresaResposta> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(empresaService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<EmpresaResposta> criar(@Valid @RequestBody EmpresaRequest request) {
        return ResponseEntity.ok(empresaService.criar(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmpresaResposta> atualizar(@PathVariable Long id, @Valid @RequestBody EmpresaRequest request) {
        return ResponseEntity.ok(empresaService.atualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        empresaService.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
