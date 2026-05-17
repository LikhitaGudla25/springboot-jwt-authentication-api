package com.project.jwt;

import java.util.Date;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtUtil {

    private final String SECRET_KEY =
            "mysecretkeymysecretkeymysecretkey12";

    private final long EXPIRATION_TIME =
            1000 * 60 * 60;


    public String generateToken(String username) {

        return Jwts.builder().setSubject(username)
        		.setIssuedAt(new Date())
        		.setExpiration(new Date(System.currentTimeMillis()+ EXPIRATION_TIME))
        		.signWith( Keys.hmacShaKeyFor(SECRET_KEY.getBytes()),SignatureAlgorithm.HS256).compact();
    }
    
    public String extractUsername(String token) {

        return Jwts.parserBuilder()
        		.setSigningKey( Keys.hmacShaKeyFor(SECRET_KEY.getBytes()))
        		.build()
        		.parseClaimsJws(token)
        		.getBody().getSubject();
    }
    
    public Date extractExpiration(String token) {

        return Jwts.parserBuilder().setSigningKey(Keys.hmacShaKeyFor(SECRET_KEY.getBytes()))
        		.build()
        		.parseClaimsJws(token)
        		.getBody()
        		.getExpiration();
    }
    
    public boolean isTokenExpired(String token) {

        return extractExpiration(token)
                .before(new Date());
    }
    
    public boolean validateToken(
            String token,
            UserDetails userDetails) {

        final String username =
                extractUsername(token);

        return username.equals(userDetails.getUsername()) && !isTokenExpired(token);
    }
}