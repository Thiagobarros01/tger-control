package br.com.tgercontrol.infra.security;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "jwt")
public class JwtPropriedades {
    private String emissor;
    private String segredo;
    private long expiracaoEmMinutos;

    public String getEmissor() {
        return emissor;
    }

    public void setEmissor(String emissor) {
        this.emissor = emissor;
    }

    public String getSegredo() {
        return segredo;
    }

    public void setSegredo(String segredo) {
        this.segredo = segredo;
    }

    public long getExpiracaoEmMinutos() {
        return expiracaoEmMinutos;
    }

    public void setExpiracaoEmMinutos(long expiracaoEmMinutos) {
        this.expiracaoEmMinutos = expiracaoEmMinutos;
    }
}
