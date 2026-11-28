package com.example.inayath_e_kart.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.util.Date;
import java.time.Instant;

@Service
public class JwtService {

    private final SecretKey signingKey;
    private final long expirationMillis;

    public JwtService(
            @Value("${jwt.secret}") String secret,
            @Value("{jwt.expiration}") long expirationMillis) {
        this.signingKey = Keys.hmacShaKeyFor(
                Decoders.BASE64.decode(secret)
        );
        this.expirationMillis = expirationMillis;
    }

    // Generate JWT
    public String generateToken(String email){

        Instant issuedAt = Instant.now();
        Instant expiration = issuedAt.plusMillis(expirationMillis);

        return Jwts.builder()
                .subject(email)
                .issuedAt(Date.from(issuedAt))
                .expiration(Date.from(expiration))
                .signWith(signingKey)
                .compact();
    }

    // Extract email from JWT
    public String extractUsername(String token){
        return extractAllClaims(token).getSubject();
    }

    // Extract issued time
    public Instant extractIssuedAt(String token){
        return extractAllClaims(token).getIssuedAt().toInstant();
    }

    // Extract expiration time
    public Instant extractExpiration(String token){
        return extractAllClaims(token).getExpiration().toInstant();
    }

    // Validate JWT
    public boolean isTokenValid(
            String token,
            UserDetails userDetails) {
        try{
            Claims claims = extractAllClaims(token);

            return claims.getSubject().equals(userDetails.getUsername())
                    && claims.getExpiration().after(new Date());
        }   catch (JwtException | IllegalArgumentException e){
                return false;
        }
    }

    // Parse and verify JWT
    private Claims extractAllClaims(String token){

        return Jwts.parser()
                .verifyWith(signingKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public long getExpirationMillis() {
        return expirationMillis;
    }


}
