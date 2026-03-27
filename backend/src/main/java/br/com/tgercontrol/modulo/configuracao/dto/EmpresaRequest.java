package br.com.tgercontrol.modulo.configuracao.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmpresaRequest {

    @NotBlank
    private String descricao;

    @NotBlank
    private String cnpj;
}
