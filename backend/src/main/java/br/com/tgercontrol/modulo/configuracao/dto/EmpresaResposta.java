package br.com.tgercontrol.modulo.configuracao.dto;

import java.time.OffsetDateTime;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class EmpresaResposta {
    private Long id;
    private String descricao;
    private String cnpj;
    private OffsetDateTime dataCriacao;
    private OffsetDateTime dataAtualizacao;
    private String usuarioCriacao;
    private String usuarioAtualizacao;
}
