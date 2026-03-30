package com.netflix.apigateway.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;

@Component
public class JwtUtil {

	private final String SECRET = "mysecretkeymysecretkeymysecretkey"; // >= 32 chars

    private final Key key = Keys.hmacShaKeyFor(SECRET.getBytes());

    public void validateToken(String token) {
        Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token);
    }

    public String extractUsername(String token) {
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();

        return claims.getSubject();
    }
    
    public String extractRole(String token) {
    	Claims claims = Jwts.parserBuilder()
    				.setSigningKey(key)
    				.build()
    				.parseClaimsJws(token)
    				.getBody();
    	return claims.get("role", String.class);
    }
}