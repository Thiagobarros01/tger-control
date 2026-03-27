package br.com.tgercontrol.modulo.configuracao.dto;

import java.time.OffsetDateTime;
import java.util.Set;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class AutenticacaoResposta {
    private String token;
    private OffsetDateTime expiracao;
    private Long usuarioId;
    private String email;
    private Set<String> roles;
}
