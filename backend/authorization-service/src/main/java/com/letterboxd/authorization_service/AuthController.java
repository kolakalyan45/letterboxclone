package com.letterboxd.authorization_service;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@RestController
@RequestMapping("api/auth")
public class AuthController {
	
	authProxy authProxy;
	
	 public AuthController(com.letterboxd.authorization_service.authProxy authProxy) {
		super();
		this.authProxy = authProxy;
	}

	private static final String SECRET = "my-super-secret-key-which-is-long-enough-to-sign-jwt-token";
	    private static final long EXPIRATION_TIME = 1000 * 60 * 60 * 60; // 60 hours

	    private Key getsingkey() {
	        return Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));
	    }

	   @GetMapping("/token")
      public boolean validateToken(@RequestParam String token) {
		  
		   try {
			
				Map<String, Object> payload = extractPayload(token);
				
				String email = (String) payload.get("sub");
				
				ResponseEntity<String> userRole = authProxy.getUserDetails(email);
				
			 return userRole.getBody().equals((String) payload.get("role")) && !isExpired(payload.get("exp"));
			
		} catch (Exception e) {
		return false;
		}

	   }

	

	   private boolean isExpired(Object expClaim) {
		    if (expClaim == null) return true;

		    long expSeconds = Long.parseLong(expClaim.toString()); // JWT exp is in seconds
		    long currentSeconds = System.currentTimeMillis() / 1000;

		    return currentSeconds > expSeconds;
		}
	   
	   @GetMapping("/extractpayload")
	   public Map<String, Object> extractPayloadMethod(@RequestParam String token){
		   return extractPayload(token);
	   }
	   
	   
	   
	   public Map<String, Object> extractPayload(String token) {
	       try {
	           Claims claims = Jwts.parserBuilder()
	                   .setSigningKey(getsingkey())
	                   .build()
	                   .parseClaimsJws(token)
	                   .getBody();
	           return claims;
	       } catch (Exception e) {
	           System.err.println("JWT parsing failed: " + e.getClass().getSimpleName() + " - " + e.getMessage());
	           throw e;
	       }
	   }


}
