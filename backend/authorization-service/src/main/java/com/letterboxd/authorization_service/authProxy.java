package com.letterboxd.authorization_service;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "authentication-service")
public interface authProxy {
	
	   @GetMapping("/api/auth/getdetails")
	   public ResponseEntity<String> getUserDetails(@RequestParam String email);

}
