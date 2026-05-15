package com.rit.HR.performance_management_system.security;


import java.util.Date;
import io.jsonwebtoken.Claims;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {
	
	private final java.security.Key SECRET_KEY = Keys.hmacShaKeyFor("deepak-super-secure-jwt-secret-key-2026!!".getBytes());
	
	public String generateToken(String username) {
		return Jwts.builder()
				.setSubject(username)
				.setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60))
				.signWith(SECRET_KEY, SignatureAlgorithm.HS256)
				.compact();
	}
	
	public String extractUsername(String token) {
		return getClaims(token).getSubject();
	}
	
	
	public Claims getClaims(String token) {
		return Jwts.parserBuilder()
				.setSigningKey(SECRET_KEY)
				.build()
				.parseClaimsJws(token)
				.getBody();
	}
	
	public Boolean validateToken (String token,String username) {
		return username.equals(extractUsername(token)) && !isTokenExpired(token);
	}
	private Date extractExpiration(String token) {
		return getClaims(token).getExpiration();
	}
	
	private boolean isTokenExpired(String token) {
		return extractExpiration(token).before(new Date());
	}
	


}
