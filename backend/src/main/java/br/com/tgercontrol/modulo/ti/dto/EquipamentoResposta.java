package br.com.tgercontrol.modulo.ti.dto;

import br.com.tgercontrol.modulo.ti.entity.StatusEquipamento;
import br.com.tgercontrol.modulo.ti.entity.TipoEquipamento;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class EquipamentoResposta {
    private Long id;
    private String descricao;
    private TipoEquipamento tipoEquipamento;
    private String setor;
    private Long responsavelId;
    private String responsavelNome;
    private String ip;
    private boolean ativo;
    private boolean terceirizado;
    private String imei;
    private String ram;
    private String memoriaInterna;
    private String adicionais;
    private StatusEquipamento status;
    private BigDecimal valor;
    private OffsetDateTime dataCriacao;
    private OffsetDateTime dataAtualizacao;
    private String usuarioCriacao;
    private String usuarioAtualizacao;
}
