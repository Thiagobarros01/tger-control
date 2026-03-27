package br.com.tgercontrol.modulo.ti.dto;

import br.com.tgercontrol.modulo.ti.entity.StatusContrato;
import br.com.tgercontrol.modulo.ti.entity.TipoTermo;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ContratoTermoRequest {

    @NotNull
    private TipoTermo tipoTermo;

    @NotNull
    private Long responsavelId;

    @NotNull
    private Long equipamentoId;

    @NotNull
    private StatusContrato status;

    private LocalDate dataInicio;
    private LocalDate dataFim;
}
