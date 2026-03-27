package br.com.tgercontrol.modulo.configuracao.dto;

import br.com.tgercontrol.modulo.configuracao.entity.Papel;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.Set;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UsuarioAtualizacaoRequest {

    @NotBlank
    private String nome;

    private String rg;
    private String cpf;
    private String endereco;
    private String cep;
    private String cidade;
    private String uf;

    @NotBlank
    @Email
    private String email;

    @Size(min = 6, message = "A senha deve ter pelo menos 6 caracteres")
    private String senha;

    private boolean ativo = true;

    private Set<Papel> roles;
}
