package com.example.demo.Util;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;

@Component
public class Jwtutil {

    private final String secret =
            "naveen_secret_key_which_is_very_secure_123";

    private final long expire = 3600000; // 1 hour

    private final Key secretKey =
            Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));

    public String generateToken(String email) {
        long now = System.currentTimeMillis();
        return io.jsonwebtoken.Jwts.builder()
                .setSubject(email)
                .setIssuedAt(new java.util.Date(now))
                .setExpiration(new java.util.Date(now + expire))
                .signWith(secretKey, SignatureAlgorithm.HS256)
                .compact();
    }
    public String extractEmail(String token)
    {
        return io.jsonwebtoken.Jwts.parserBuilder()
                .setSigningKey(secretKey)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }
    public boolean validateToken(String token)
    {
        try{
            extractEmail(token);
            return true;
        }
        catch(JwtException exception)
        {
            return false;
        }
    }
}
