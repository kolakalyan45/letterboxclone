package com.letterbox.followunfollow_service.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.letterbox.followunfollow_service.repos.FollowingRepo;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("api/follunfoll/following")
public class FollowingController {
	
	FollowingRepo followingRepo;
	
	@PostMapping("follow/{fId}")
	private ResponseEntity<?> addFollowing(@PathVariable int fId,HttpServletRequest http){
		int userId= (int) http.getAttribute("userId");
		
		
		return ResponseEntity.ok(true);
	}
	
	

}
