package com.letterboxd.movie_service;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import javax.swing.text.html.parser.Entity;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
@RestController
@RequestMapping("api/movie")
public class MovieController {

	
	
	@GetMapping("/search")
	private ResponseEntity<?> fetchmovies(@RequestParam String query){
		String url = "http://www.omdbapi.com/?apikey=b1536d76&s="+query;
	   System.err.println(url);
	    RestTemplate restTemplate  = new RestTemplate();
	    HttpHeaders header = new HttpHeaders();
	    header.setContentType(MediaType.APPLICATION_JSON);
	    HttpEntity<Void> entity = new HttpEntity<Void>(header);
	    
	ResponseEntity<String> responseEntity =    restTemplate.exchange(url, HttpMethod.GET,entity,String.class);
	
	return ResponseEntity.ok().body(responseEntity.getBody());
			
	}
	
	@GetMapping("/fetchmovie/{id}")
	private ResponseEntity<?> fetchmoviebyId(@PathVariable String id){
	
		Movie resString =fetchmovieApi(id);
	return ResponseEntity.ok().body(resString) ;
			
	}

	


	@GetMapping("/fetchposter/{id}")
	private ResponseEntity<?> fetchposteradd(@PathVariable String id){
		Movie movidetails = fetchmovieApi(id);
	  Posteradress pt = new Posteradress();
	  pt.setMoviId(id);
	  pt.setPosterURL(movidetails.getPoster());
		return ResponseEntity.ok().body(pt);
	}
	
	private Movie fetchmovieApi(String id) {
		String url = "https://www.omdbapi.com/?apikey=b1536d76&i="+id;
 	    RestTemplate restTemplate  = new RestTemplate();
    HttpHeaders header = new HttpHeaders();
    header.setContentType(MediaType.APPLICATION_JSON);
    HttpEntity<Void> entity = new HttpEntity<Void>(header);
    ResponseEntity<Movie> res =  restTemplate.exchange(url, HttpMethod.GET,entity,Movie.class);
    return res.getBody();
	}
}
