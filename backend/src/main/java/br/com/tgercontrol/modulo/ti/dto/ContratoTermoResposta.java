package br.com.tgercontrol.modulo.ti.dto;

import br.com.tgercontrol.modulo.ti.entity.StatusContrato;
import br.com.tgercontrol.modulo.ti.entity.TipoTermo;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ContratoTermoResposta {
    private Long id;
    private TipoTermo tipoTermo;
    private Long responsavelId;
    private String responsavelNome;
    private Long equipamentoId;
    private String equipamentoDescricao;
    private StatusContrato status;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private OffsetDateTime dataCriacao;
    private OffsetDateTime dataAtualizacao;
    private String usuarioCriacao;
    private String usuarioAtualizacao;
}
