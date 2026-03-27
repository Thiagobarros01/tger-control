package br.com.tgercontrol.infra.excecao;

import java.time.OffsetDateTime;
import java.util.List;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ErroResposta {
    private OffsetDateTime instante;
    private int status;
    private String erro;
    private String mensagem;
    private String caminho;
    private List<String> detalhes;
}
