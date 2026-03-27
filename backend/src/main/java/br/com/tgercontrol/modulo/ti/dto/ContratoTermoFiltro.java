package br.com.tgercontrol.modulo.ti.dto;

import br.com.tgercontrol.modulo.ti.entity.StatusContrato;
import br.com.tgercontrol.modulo.ti.entity.TipoTermo;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ContratoTermoFiltro {
    private TipoTermo tipoTermo;
    private StatusContrato status;
    private Long responsavelId;
    private Long equipamentoId;
}
