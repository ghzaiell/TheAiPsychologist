package org.example.authservice.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;

@Component
public class JwtUtil {
    // === LOCAL JWT generation using HS512 ===

    @Value("${jwt.secret}")
    private String localSecret;
    private final long expiration = 1000 * 60 * 60 * 10;
    public String generateToken(String username , List<String> roles) {
        return Jwts.builder()
                .setSubject(username)
                .claim("roles" , roles)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(SignatureAlgorithm.HS512, localSecret.getBytes())
                .compact();
    }
}
