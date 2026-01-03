package com.security.basicauth.Util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JWTutil {

    private static final String SECRET = "mysecretkeymysecretkeymysecretkey12345";
    private static final SecretKey key = Keys.hmacShaKeyFor(SECRET.getBytes());
    private static final long EXPIRATION_TIME = 1000 * 60 * 60; // 1 hour

    public static String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }
    // extract the userName from the databases
    public String extractUsername(String token){
        return extractClaims(token).getSubject();
    }

    private static Claims extractClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    // here the validate Token means check
    public boolean validateToken(String username, UserDetails userDetails, String token){
        // check if username is same as username in userDetails
        return username.equals(userDetails.getUsername()) && isTokenExpired(token);
        // check if token is not expired

    }

    // check token is expired 
    private boolean isTokenExpired(String token) {
        return extractClaims(token).getExpiration().before(new Date());

    }
}
