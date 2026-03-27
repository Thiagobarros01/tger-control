package br.com.tgercontrol.infra.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;
import java.util.List;
import javax.crypto.SecretKey;
import org.springframework.stereotype.Service;

@Service
public class JwtService {

    private final JwtPropriedades propriedades;
    private final SecretKey chave;

    public JwtService(JwtPropriedades propriedades) {
        this.propriedades = propriedades;
        this.chave = Keys.hmacShaKeyFor(propriedades.getSegredo().getBytes(StandardCharsets.UTF_8));
    }

    public String gerarToken(String assunto, List<String> roles) {
        Instant agora = Instant.now();
        Instant expiracao = agora.plusSeconds(propriedades.getExpiracaoEmMinutos() * 60);

        return Jwts.builder()
            .setIssuer(propriedades.getEmissor())
            .setSubject(assunto)
            .claim("roles", roles)
            .setIssuedAt(Date.from(agora))
            .setExpiration(Date.from(expiracao))
            .signWith(chave, SignatureAlgorithm.HS256)
            .compact();
    }

    public Claims validarToken(String token) {
        return Jwts.parserBuilder()
            .setSigningKey(chave)
            .build()
            .parseClaimsJws(token)
            .getBody();
    }
}
