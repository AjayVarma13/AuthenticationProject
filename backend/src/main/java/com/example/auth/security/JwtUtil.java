package com.example.auth.security;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JwtUtil {

    @Value("${app.jwt.secret}")
    private String secret;

    @Value("${app.jwt.expiration}")
    private long expiration;

    public String generateToken(String username) {

        return Jwts.builder()
                .subject(username)
                .issuedAt(new Date())
                .expiration(
                        new Date(
                                System.currentTimeMillis()
                                        + expiration))
                .signWith(
                        Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret)))
                .compact();
    }
    public boolean validateToken(String token) {

    Jwts.parser()
            .verifyWith(
                    Keys.hmacShaKeyFor(
                            Decoders.BASE64.decode(secret)
                    )
            )
            .build()
            .parseSignedClaims(token);

    return true;
}
}