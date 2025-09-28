package com.letterboxd.authentication_service.Security;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.Map;

import javax.crypto.SecretKey;

import org.hibernate.annotations.processing.Find;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.websocket.Decoder;

@Component
public class JwtTokenGenerate {

	  private static final String SECRET = "my-super-secret-key-which-is-long-enough-to-sign-jwt-token";
	    private static final long EXPIRATION_TIME = 1000 * 60 * 60 * 60; // 60 hours

	    private Key getsingkey() {
	        return Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));
	    }
	public String GenerateToken(Map<String, String> claims,String email) {
	
		return Jwts.builder()
				.setClaims(claims)
				.setSubject(email)
				.setIssuedAt(new Date(System.currentTimeMillis()))
				.setExpiration(new Date(System.currentTimeMillis()+EXPIRATION_TIME))
				.signWith(getsingkey())
				.compact();
	}
	

}

