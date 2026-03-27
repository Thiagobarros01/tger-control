package br.com.tgercontrol.modulo.configuracao.dto;

import br.com.tgercontrol.modulo.configuracao.entity.Papel;
import java.time.OffsetDateTime;
import java.util.Set;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class UsuarioResposta {
    private Long id;
    private String nome;
    private String rg;
    private String cpf;
    private String endereco;
    private String cep;
    private String cidade;
    private String uf;
    private String email;
    private boolean ativo;
    private Set<Papel> roles;
    private OffsetDateTime dataCriacao;
    private OffsetDateTime dataAtualizacao;
    private String usuarioCriacao;
    private String usuarioAtualizacao;
}
