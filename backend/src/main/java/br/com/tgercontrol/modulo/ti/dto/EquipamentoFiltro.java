package br.com.tgercontrol.modulo.ti.dto;

import br.com.tgercontrol.modulo.ti.entity.StatusEquipamento;
import br.com.tgercontrol.modulo.ti.entity.TipoEquipamento;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EquipamentoFiltro {
    private String descricao;
    private String setor;
    private TipoEquipamento tipoEquipamento;
    private StatusEquipamento status;
    private Boolean ativo;
    private Boolean terceirizado;
}
