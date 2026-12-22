package com.studentmanagement.studentmanagementsystem.security;
import java.util.Base64;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {
    @Value("${jwt.secret}")
    private String secret;

    public String generateToken(String username,String role){
        System.out.println("Secret length: " + secret.length());
        SecretKey key=Keys.hmacShaKeyFor(
            Base64.getDecoder().decode(secret)
        );

        return Jwts.builder()
        .subject(username)
        .claim("role",role)
        .issuedAt(new Date())
        .expiration(new Date(System.currentTimeMillis() + 1000*60*60))
        .signWith(key)
        .compact();
    }
    public String extractUsername(String token){
        SecretKey key=Keys.hmacShaKeyFor(
            Base64.getDecoder().decode(secret)
        );
        return Jwts.parser()
        .verifyWith(key)
        .build()
        .parseSignedClaims(token)
        .getPayload()
        .getSubject();
    }
}
