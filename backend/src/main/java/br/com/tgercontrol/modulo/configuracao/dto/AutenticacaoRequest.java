package br.com.tgercontrol.modulo.configuracao.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AutenticacaoRequest {

    @NotBlank
    @Email
    private String email;

    @NotBlank
    private String senha;
}
