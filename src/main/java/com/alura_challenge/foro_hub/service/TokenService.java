package com.alura_challenge.foro_hub.service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.alura_challenge.foro_hub.model.Usuario;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.util.Date;

@Service
public class TokenService {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private Long expiration;

    public String generarToken(Usuario usuario) {
        Date ahora = new Date();
        Date expira = new Date(ahora.getTime() + expiration);

        return JWT.create()
                .withIssuer("foro_hub")
                .withSubject(usuario.getUsername())
                .withIssuedAt(ahora)
                .withExpiresAt(expira)
                .sign(Algorithm.HMAC256(secret));
    }
}
