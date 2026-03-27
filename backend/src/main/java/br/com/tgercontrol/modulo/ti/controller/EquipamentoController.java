package br.com.tgercontrol.modulo.ti.controller;

import br.com.tgercontrol.modulo.ti.dto.EquipamentoFiltro;
import br.com.tgercontrol.modulo.ti.dto.EquipamentoRequest;
import br.com.tgercontrol.modulo.ti.dto.EquipamentoResposta;
import br.com.tgercontrol.modulo.ti.service.EquipamentoService;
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
@RequestMapping("/api/ti/equipamentos")
public class EquipamentoController {

    private final EquipamentoService equipamentoService;

    public EquipamentoController(EquipamentoService equipamentoService) {
        this.equipamentoService = equipamentoService;
    }

    @GetMapping
    public ResponseEntity<Page<EquipamentoResposta>> listar(@ModelAttribute EquipamentoFiltro filtro,
                                                           @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(equipamentoService.listar(filtro, pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EquipamentoResposta> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(equipamentoService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<EquipamentoResposta> criar(@Valid @RequestBody EquipamentoRequest request) {
        return ResponseEntity.ok(equipamentoService.criar(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EquipamentoResposta> atualizar(@PathVariable Long id, @Valid @RequestBody EquipamentoRequest request) {
        return ResponseEntity.ok(equipamentoService.atualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        equipamentoService.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
