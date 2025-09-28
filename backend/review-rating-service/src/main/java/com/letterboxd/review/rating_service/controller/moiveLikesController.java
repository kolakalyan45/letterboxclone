package com.letterboxd.review.rating_service.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.letterboxd.review.rating_service.movies.movieLikes;
import com.letterboxd.review.rating_service.repos.movieLikesrepo;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("api/rera/movielike")
public class moiveLikesController {
	
	
	movieLikesrepo movieLikesrepo;
	
	public moiveLikesController(com.letterboxd.review.rating_service.repos.movieLikesrepo movieLikesrepo) {
		super();
		this.movieLikesrepo = movieLikesrepo;
	}

	@PostMapping("addLike/{movieId}")
	private ResponseEntity<?> addMovielike(@PathVariable String movieId,HttpServletRequest http){
		
		int userId = (int) http.getAttribute("userId");
		
		movieLikes movieLikes = new movieLikes();
		movieLikes.setMovieId(movieId);
		movieLikes.setUserId(userId);
		movieLikesrepo.save(movieLikes);
		return ResponseEntity.ok(true);	
	}
	
	@DeleteMapping("unlike/{movieId}")
	private ResponseEntity<?> unlikemovie(@PathVariable String movieId,HttpServletRequest http){
	

		int userId = (int) http.getAttribute("userId");
	
		if(!movieLikesrepo.existsByMovieIdAndUserId(movieId, userId))return ResponseEntity.badRequest().build();
		
		movieLikesrepo.deleteByMovieIdAndUserId(movieId, userId);
		return ResponseEntity.ok(true);
	}
	
	
	@GetMapping("fetchusers/{movieId}")
	private ResponseEntity<?> fetchUsers(@PathVariable String movieId){
		List<movieLikes> allusers= movieLikesrepo.findByMovieId(movieId);
		return ResponseEntity.ok(allusers);
 	}
	
	@GetMapping("fetchmovies/{userId}")
	private ResponseEntity<?> fetchmovies(@PathVariable int userId){
		List<movieLikes> allusers= movieLikesrepo.findByUserId(userId);
		return ResponseEntity.ok(allusers);
 	}

	
	
	

}
