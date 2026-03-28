package br.com.tgercontrol.modulo.configuracao.dto;

import java.time.LocalDateTime;
import java.util.Set;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class AutenticacaoResposta {
    private String token;
    private LocalDateTime expiracao;
    private Long usuarioId;
    private String email;
    private Set<String> roles;
}
