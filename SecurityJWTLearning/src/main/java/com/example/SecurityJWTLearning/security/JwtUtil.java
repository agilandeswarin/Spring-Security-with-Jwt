package com.example.SecurityJWTLearning.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;


@Component
public class JwtUtil {

         private  final SecretKey secretKey;

         public JwtUtil(@Value("${jwt.secret}") String secret){
             this.secretKey=Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret));
         }

         //generate token

    public  String generateToken(String username){
             return Jwts.builder()
                     .subject(username)
                     .issuedAt(new Date())
                     .expiration(new Date(System.currentTimeMillis()+1000 * 60 * 60))
                     .signWith(secretKey)
                     .compact();
    }

    //extract username

    public String extractUsername(String token){
             return extractAllClaims(token).getSubject();
    }


    //validate token
    public boolean validateToken(String token,String username){
             String tokenUsername=extractUsername(token);
             return tokenUsername.equals(username) && !isTokenExpired(token);
    }

    //Token expired or not
    private boolean isTokenExpired(String token) {
             return extractAllClaims(token).getExpiration().before(new Date());
    }

    //read the information
    private Claims extractAllClaims(String token) {

             return Jwts.parser()
                     .verifyWith(secretKey)
                     .build()
                     .parseSignedClaims(token)
                     .getPayload();
    }
}