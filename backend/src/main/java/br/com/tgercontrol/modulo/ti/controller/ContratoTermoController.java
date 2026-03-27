package br.com.tgercontrol.modulo.ti.controller;

import br.com.tgercontrol.modulo.ti.dto.ContratoTermoFiltro;
import br.com.tgercontrol.modulo.ti.dto.ContratoTermoRequest;
import br.com.tgercontrol.modulo.ti.dto.ContratoTermoResposta;
import br.com.tgercontrol.modulo.ti.service.ContratoTermoService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ti/contratos-termos")
public class ContratoTermoController {

    private final ContratoTermoService contratoTermoService;

    public ContratoTermoController(ContratoTermoService contratoTermoService) {
        this.contratoTermoService = contratoTermoService;
    }

    @GetMapping
    public ResponseEntity<Page<ContratoTermoResposta>> listar(@ModelAttribute ContratoTermoFiltro filtro,
                                                             @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(contratoTermoService.listar(filtro, pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContratoTermoResposta> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(contratoTermoService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<ContratoTermoResposta> criar(@Valid @RequestBody ContratoTermoRequest request) {
        return ResponseEntity.ok(contratoTermoService.criar(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ContratoTermoResposta> atualizar(@PathVariable Long id, @Valid @RequestBody ContratoTermoRequest request) {
        return ResponseEntity.ok(contratoTermoService.atualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        contratoTermoService.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
