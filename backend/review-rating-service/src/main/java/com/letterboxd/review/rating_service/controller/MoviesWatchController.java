package com.letterboxd.review.rating_service.controller;

import org.springframework.data.domain.Pageable; // ✅ Correct Pageable

import java.net.http.HttpRequest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.apache.catalina.connector.Response;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.letterboxd.review.rating_service.movies.movieWatched;
import com.letterboxd.review.rating_service.proxy.AuthProxy;

import com.letterboxd.review.rating_service.reponses.watchedReponse;
import com.letterboxd.review.rating_service.repos.movieRatingrepo;
import com.letterboxd.review.rating_service.repos.moviewWatchedRepo;

import io.jsonwebtoken.lang.Arrays;
import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("api/rera/moviewatched")
public class MoviesWatchController {
	
	
	moviewWatchedRepo moviewWatchedRepo;
	AuthProxy authProxy;
	movieRatingrepo movieRatingrepo;
	
	
	

	
	
	
	public MoviesWatchController(com.letterboxd.review.rating_service.repos.moviewWatchedRepo moviewWatchedRepo,
			AuthProxy authProxy, com.letterboxd.review.rating_service.repos.movieRatingrepo movieRatingrepo) {
		super();
		this.moviewWatchedRepo = moviewWatchedRepo;
		this.authProxy = authProxy;
		this.movieRatingrepo = movieRatingrepo;
	}

	@DeleteMapping("removeWatch/{movieId}")
	private ResponseEntity<?> removeWatch(@PathVariable String movieId,HttpServletRequest http){
		
		   int userId = (int) http.getAttribute("userId");
		   if(movieRatingrepo.existsByUserIdAndMovieId(userId, movieId)) {
			   return ResponseEntity.badRequest().body("Sorry already u rated this movie");
		   }
		   deleteMovieWatch(userId, movieId);
		   return ResponseEntity.ok().build();
		   
	}

	@PostMapping("/addfilm/{movieId}")
	public ResponseEntity<?> addWatch(@PathVariable String movieId, HttpServletRequest http) {
	    try {
	        int userId = (int) http.getAttribute("userId");

	      addMovie(userId, movieId);
	        return ResponseEntity.ok("Movie added successfully.");

	    } catch (Exception e) {
	        e.printStackTrace();
	        return ResponseEntity.status(500).body("Internal Server Error: " + e.getMessage());
	    }
	}

	@GetMapping("/list/{userid}")
	private ResponseEntity<?> getListWatched(@PathVariable int userid,@RequestParam("pageno") int pageno){
	
		int defaultSize=50;
		Pageable pageable = PageRequest.of(pageno, defaultSize);
		   Page<movieWatched> page = moviewWatchedRepo.findByuserId(userid, pageable);
		

		    return ResponseEntity.ok(new watchedReponse<>(page));
		
	}
	
	
	public boolean hasUserWatchedMovie(int userId, String movieId) {
	    Optional<movieWatched> optional = moviewWatchedRepo.findByuserId(userId);

	    if (optional.isPresent()) {
	        List<String> watchedMovies = optional.get().getMovieId();
	        return watchedMovies.contains(movieId);
	    }

	    return false;
	}
	
	public void addMovie(int userId,String movieId) {
		
		 Optional<movieWatched> optionalMovieWatched = moviewWatchedRepo.findByuserId(userId);

	        if (optionalMovieWatched.isEmpty()) {
	        	  movieWatched newWatch = new movieWatched();
		            newWatch.setUserId(userId);
		            newWatch.setMovieId(new ArrayList<>(List.of(movieId)));
		            moviewWatchedRepo.save(newWatch);
	        } else {
	          
	            movieWatched existing = optionalMovieWatched.get();

	            List<String> movieIds = existing.getMovieId();
	            if (movieIds == null) {
	                movieIds = new ArrayList<>();
	            }

	            
	                movieIds.add(movieId);
	            

	            existing.setMovieId(movieIds);
	            moviewWatchedRepo.save(existing);
	        }

	}

	public void deleteMovieWatch(int userId,String movie) {
	
		 Optional<movieWatched> optionalMovieWatched = moviewWatchedRepo.findByuserId(userId);
         movieWatched movieWatched = optionalMovieWatched.get();
		 List<String> allMovies = movieWatched.getMovieId();
		 
		 allMovies.remove(movie);
	
		 movieWatched.setMovieId(allMovies);
		 
		 moviewWatchedRepo.save(movieWatched);
		 
	}

}
