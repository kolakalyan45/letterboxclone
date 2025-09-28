package com.letterboxd.movie_service.watchlist.security;

import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient("authorization-service")
public interface authProxy {
	
	     @GetMapping("/api/auth/token")
	    boolean validateToken(@RequestParam String token);
	     
	     
	     @GetMapping("/api/auth/extractpayload")
		 Map<String, Object>  extractPayloadMethod(@RequestParam String token);
	  
}
