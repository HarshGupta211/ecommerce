package org.authservice.security;

import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.*;
import org.authservice.entity.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String secret;

    public String generateToken(String email){
        Date now = new Date();
        long expiration = 3600000;
        Date expiry = new Date(now.getTime() + expiration);

        return Jwts.builder()
                .subject(email)
                .issuedAt(now)
                .expiration(expiry)
                .signWith(Keys.hmacShaKeyFor(secret.getBytes()))
                .compact();
    }

    public String extractUsername(String token){
        return Jwts.parser()
                .verifyWith(
                        Keys.hmacShaKeyFor(
                                secret.getBytes()
                        )
                )
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }

    public boolean validateToken(String token, User user){
        String username = extractUsername(token);
        return username.equals(user.getEmail()) && !isExpired(token);
    }

    private boolean isExpired(String token){

        Date expiry =
                Jwts.parser()
                        .verifyWith(
                                Keys.hmacShaKeyFor(
                                        secret.getBytes()
                                )
                        )
                        .build()
                        .parseSignedClaims(token)
                        .getPayload()
                        .getExpiration();


        return expiry.before(new Date());
    }
}
