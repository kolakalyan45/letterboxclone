package com.letterboxd.review.rating_service.movies;

import java.util.List;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class MyComment {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	private String content;
	
	@ElementCollection
	private List<Integer> likedUsers;
	
	private int author;
	
	
	  public int getAuthor() {
		return author;
	}


	public void setAuthor(int author) {
		this.author = author;
	}


	@ManyToOne
	  @JoinColumn(name = "movie_comment_id")
	private movieComment movieComment;


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getContent() {
		return content;
	}


	public void setContent(String content) {
		this.content = content;
	}


	public List<Integer> getLikedUsers() {
		return likedUsers;
	}


	public void setLikedUsers(List<Integer> likedUsers) {
		this.likedUsers = likedUsers;
	}


	public movieComment getMovieComment() {
		return movieComment;
	}


	public void setMovieComment(movieComment movieComment) {
		this.movieComment = movieComment;
	}
	
	
	
	
	
}
