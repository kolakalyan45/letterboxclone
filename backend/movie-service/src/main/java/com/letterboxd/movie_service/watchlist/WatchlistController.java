package com.letterboxd.movie_service.watchlist;

import java.util.List;
import java.util.stream.Collectors;

import org.apache.catalina.connector.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/movies/watchlist")
public class WatchlistController {
	
	watchlistRepo watchlistRepo;
	
	
	
	public WatchlistController(com.letterboxd.movie_service.watchlist.watchlistRepo watchlistRepo) {
		super();
		this.watchlistRepo = watchlistRepo;
	}



	@PostMapping("/add")
	private ResponseEntity<?> addMovietoList(@RequestBody WatchList watchList){
		
		watchlistRepo.save(watchList);
		return ResponseEntity.ok(true);
	}
	
	@GetMapping("/getall/{userid}")
	private ResponseEntity<?> getAllList(@PathVariable int userid){
	List<WatchList> allWatchLists = watchlistRepo.findByuserId(userid);
	List<String> movieIds = allWatchLists.stream()
			.flatMap(w -> w.getMovieId().stream())
			.collect(Collectors.toList());
	
	return ResponseEntity.ok().body(movieIds);
	
		
	}
	
	
	@DeleteMapping("/remove")
	private ResponseEntity<?> removeWatchList(@RequestBody WatchList removwaList){
		try {
			watchlistRepo.delete(removwaList);
		    return ResponseEntity.ok(true);	
		} catch (Exception e) {
			return ResponseEntity.badRequest().build();
		}
	}

}
