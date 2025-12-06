package com.example.zendesk_calendar.service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class JwtService {

    // Troque por uma value vinda de application.properties em produção
    private static final String SECRET = "SECRETO_SUPER_SEGURO_TROQUE_ISTO";
    private static final long EXP_MS = 1000L * 60 * 60 * 24; // 24 horas

    // Gera token a partir de Authentication (usado pelo AuthController)
    public String generateToken(Authentication authentication) {
        String username = authentication.getName();
        return generateTokenForUsername(username);
    }

    // Conveniência: gera token direto a partir do username
    public String generateToken(String username) {
        return generateTokenForUsername(username);
    }

    // Implementação real de geração
    private String generateTokenForUsername(String username) {
        Date now = new Date();
        Date exp = new Date(now.getTime() + EXP_MS);

        return JWT.create()
                .withSubject(username)
                .withIssuedAt(now)
                .withExpiresAt(exp)
                .sign(Algorithm.HMAC256(SECRET));
    }

    // (opcional) metodo para validar/extrair subject
    public String extractUsername(String token) {
        return JWT.require(Algorithm.HMAC256(SECRET))
                .build()
                .verify(token)
                .getSubject();
    }
}
