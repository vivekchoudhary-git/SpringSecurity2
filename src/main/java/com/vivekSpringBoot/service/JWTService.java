package com.vivekSpringBoot.service;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import javax.crypto.SecretKey;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JWTService {

	private String secretKey = "learningcodejava1234567890abcdefgh";         // Note : secretKey size must be atleast 256 bits(32 bytes)
	

	public String generateToken(String username) {
		
	Map<String, Object> claims = new HashMap<>();
		
	claims.put("username", username);
	
	String token = Jwts.builder().claims().add(claims).subject(username)
	.issuedAt(new Date(System.currentTimeMillis()))
	.expiration(new Date(System.currentTimeMillis()+1000*60*10)).and()            // JWT expiry time is 10 minutes
	.signWith(getKey()).compact();
	
	return token;
	
	}

	private Key getKey() {
		
		
		byte[] bytes = secretKey.getBytes(StandardCharsets.UTF_8);         // Convert secretKey string to byte array
		
		SecretKey secretKeyHMAC = Keys.hmacShaKeyFor(bytes);              // This uses HMAC-SHA256 internally
		
		return secretKeyHMAC;
	}
	
	
	private Claims extractAllClaims(String token) {
		
		Claims claims = Jwts.parser().verifyWith(decryptKey(secretKey)).build().parseSignedClaims(token).getPayload();
		
		return claims;
	}

	private SecretKey decryptKey(String secretKey) {
	
		byte[] bytes = secretKey.getBytes(StandardCharsets.UTF_8);
		
		SecretKey secretKeyHMAC = Keys.hmacShaKeyFor(bytes);
		
		return secretKeyHMAC;
	}
	
	
	private <T> T extractClaim(String token,Function<Claims, T> claimResolver) {           // to understand this learn JAVA 8 Functional Interface
		
		Claims claims = extractAllClaims(token);
		
	    return	claimResolver.apply(claims);
	}
	
	
	public String extractUserName(String token) {
		
		String subject = extractClaim(token,Claims::getSubject);           // It is equivalent to claims -> claims.getSubject()   // this is JAVA 8 concept- method reference
		
	return	subject;    
	}
	
	
	public Date extractExpiration(String token) {
		
	return	extractClaim(token,Claims::getExpiration);        // It is equivalent to claims -> claims.getExpiration()   // this is JAVA 8 concept- method reference
	}
	
	
	public Boolean validateToken(String token,UserDetails userDetails) {
		
		String userName = extractUserName(token);
		Boolean tokenExpiry = isTokenExpired(token);
		
		if(userName.equals(userDetails.getUsername()) && !tokenExpiry) {
			return true;
		}
		return false;
	}
	
	
	public Boolean isTokenExpired(String token) {
		
		Date expDate = extractExpiration(token);
		boolean result = expDate.before(new Date());
		
		return result;
	}
}



