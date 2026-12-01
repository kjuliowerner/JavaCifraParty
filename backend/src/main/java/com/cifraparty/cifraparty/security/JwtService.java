package com.cifraparty.cifraparty.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;
import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class JwtService {
    // Gera uma chave segura adequada para o HS256
    private final SecretKey chaveSecreta = Jwts.SIG.HS256.key().build();
    private final long EXPIRACAO = 86400000; // 1 dia em milissegundos

    public String gerarToken(String email) {
        return Jwts.builder()
                .subject(email)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + EXPIRACAO))
                .signWith(chaveSecreta)
                .compact();
    }

    public boolean validarToken(String token) {
        try {
            Jwts.parser()
                .verifyWith(chaveSecreta)
                .build()
                .parseSignedClaims(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}