package br.com.tgercontrol.infra.excecao;

public class ExcecaoNegocio extends RuntimeException {

    public ExcecaoNegocio(String mensagem) {
        super(mensagem);
    }
}
