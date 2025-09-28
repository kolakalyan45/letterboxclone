package com.letterbooxclone.profile_service.controller;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "authentication-service")
public interface AuthProxy {

	 @GetMapping("/existbyid/{id}")
	 public boolean existById(@PathVariable int id);
}
