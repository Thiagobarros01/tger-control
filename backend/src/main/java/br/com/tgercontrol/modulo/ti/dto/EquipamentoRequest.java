package br.com.tgercontrol.modulo.ti.dto;

import br.com.tgercontrol.modulo.ti.entity.StatusEquipamento;
import br.com.tgercontrol.modulo.ti.entity.TipoEquipamento;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EquipamentoRequest {

    @NotBlank
    private String descricao;

    @NotNull
    private TipoEquipamento tipoEquipamento;

    private String setor;

    private Long responsavelId;

    private String ip;

    private boolean ativo = true;

    private boolean terceirizado = false;

    private String imei;

    private String ram;

    private String memoriaInterna;

    private String adicionais;

    @NotNull
    private StatusEquipamento status;

    private BigDecimal valor;
}
