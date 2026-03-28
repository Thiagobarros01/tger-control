package br.com.tgercontrol.modulo.configuracao.dto;

import java.time.LocalDateTime;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class EmpresaResposta {
    private Long id;
    private String descricao;
    private String cnpj;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataAtualizacao;
    private String usuarioCriacao;
    private String usuarioAtualizacao;
}
