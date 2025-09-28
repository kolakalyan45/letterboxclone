package com.letterboxd.review.rating_service.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.letterboxd.review.rating_service.movies.MovieRating;
import com.letterboxd.review.rating_service.repos.movieRatingrepo;
import com.letterboxd.review.rating_service.repos.moviewWatchedRepo;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("api/rera/movierating")
public class movieRatingController {

	movieRatingrepo movieRatingrepo;
	moviewWatchedRepo moviewWatchedRepo;

	MoviesWatchController moviesWatchController;
	
	




	public movieRatingController(com.letterboxd.review.rating_service.repos.movieRatingrepo movieRatingrepo,
			com.letterboxd.review.rating_service.repos.moviewWatchedRepo moviewWatchedRepo,
			MoviesWatchController moviesWatchController) {
		super();
		this.movieRatingrepo = movieRatingrepo;
		this.moviewWatchedRepo = moviewWatchedRepo;
		this.moviesWatchController = moviesWatchController;
	}






	@PostMapping("addRating/{movieId}")
	private ResponseEntity<?> addMovieRating(@PathVariable String movieId,@RequestParam("rate") int rate,HttpServletRequest http){
		
		int userId  = (int) http.getAttribute("userId");
		MovieRating movieRating = new MovieRating();
		movieRating.setMovieId(movieId);
		movieRating.setRating(rate);
		movieRating.setUserId(userId);
		movieRatingrepo.save(movieRating);
		if(!moviesWatchController.hasUserWatchedMovie(userId, movieId)) {
		     moviesWatchController.addMovie(userId, movieId);
		}
		return ResponseEntity.ok().build();
		
	}
	
	@DeleteMapping("removeRating/{movieId}")
	private ResponseEntity<?> removeRating(@PathVariable String movieId,HttpServletRequest http){
		 int userId = (int) http.getAttribute("userId");
		 
	    MovieRating movieRating = movieRatingrepo.findByUserIdAndMovieId(userId, movieId);
	    
	    movieRatingrepo.delete(movieRating);
	    moviesWatchController.deleteMovieWatch(userId, movieId);
	    return ResponseEntity.ok().build();
	}
	
}
