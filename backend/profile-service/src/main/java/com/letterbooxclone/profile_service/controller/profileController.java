package com.letterbooxclone.profile_service.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.letterbooxclone.profile_service.models.PersonalDetails;
import com.letterbooxclone.profile_service.models.Top4movies;
import com.letterbooxclone.profile_service.repos.personalRepo;
import com.letterbooxclone.profile_service.repos.top4Repo;

@RestController
@RequestMapping("/personaldetails")
public class profileController{

	personalRepo personalRepo;
	top4Repo top4Repo;
	AuthProxy authProxy;
	
	
	
	

	public profileController(com.letterbooxclone.profile_service.repos.personalRepo personalRepo,
			com.letterbooxclone.profile_service.repos.top4Repo top4Repo, AuthProxy authProxy) {
		super();
		this.personalRepo = personalRepo;
		this.top4Repo = top4Repo;
		this.authProxy = authProxy;
	}

	@PostMapping("/createtop4/{userid}")
	public ResponseEntity<?> addtop4images(@PathVariable int userid, @RequestBody topfourdto topfourdto){
		
		
		if(!authProxy.existById(userid))return ResponseEntity.badRequest().body("user didn't exist");
		Top4movies top4movies = top4Repo.findByUserId(userid);
		if(topfourdto.getId() == 1)top4movies.setImg1(topfourdto.getImgadress());
		else if(topfourdto.getId() == 2)top4movies.setImg2(topfourdto.getImgadress());
		else if(topfourdto.getId() == 3)top4movies.setImg3(topfourdto.getImgadress());
		else top4movies.setImg4(topfourdto.getImgadress());
		top4Repo.save(top4movies);
		return ResponseEntity.accepted().body("successfully img added");
		
	}

	@PostMapping("/create/{userid}")
	public ResponseEntity<?> addProfiledetails(@PathVariable int userid, @RequestBody PersonalDetails personalDetails){
		
		
		if(!authProxy.existById(userid))return ResponseEntity.badRequest().body("user didn't exist");
		
		personalDetails.setUserId(userid);
		personalRepo.save(personalDetails);
		Top4movies top4movies = new Top4movies();
		top4movies.setUserId(userid);
		top4Repo.save(top4movies);
		return ResponseEntity.accepted().body("successfully saved");
		
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<?> updateProfiledetails(@PathVariable int id, @RequestBody PersonalDetails personalDetails){
		System.err.println("hello");
if(!authProxy.existById(id))return ResponseEntity.badRequest().body("user didn't exist");
		
		 PersonalDetails existPersonalDetails = personalRepo.findByuserId(id);
		 existPersonalDetails.setBio(personalDetails.getBio());
		 existPersonalDetails.setLocation(personalDetails.getLocation());
          existPersonalDetails.setSocialLinks(personalDetails.getSocialLinks());
		 existPersonalDetails.setProfileUrl(personalDetails.getProfileUrl());
		 existPersonalDetails.setUserName(personalDetails.getUserName());
		
		 personalRepo.save(existPersonalDetails);
		
		return ResponseEntity.accepted().body("successfully updated");
		
	}
	
}
