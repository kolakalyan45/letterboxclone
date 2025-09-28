package com.letterboxd.review.rating_service.movies;

import java.util.List;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class movieComment {

	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	private String movieId;
	
	
	@OneToMany(mappedBy = "movieComment")
	private List<MyComment> allcomments;


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getMovieId() {
		return movieId;
	}


	public void setMovieId(String movieId) {
		this.movieId = movieId;
	}


	public List<MyComment> getAllcomments() {
		return allcomments;
	}


	public void setAllcomments(List<MyComment> allcomments) {
		this.allcomments = allcomments;
	}


	public movieComment() {
		super();
	}


	public movieComment(String movieId) {
		super();
		this.movieId = movieId;
	}
	
	
	

	
	
}
