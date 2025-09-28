package com.letterboxd.list_service.models;

import java.util.List;

import jakarta.annotation.Generated;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class MyList {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	private String title;
	
	private boolean status;
	
	private String description;
	
	@ElementCollection
	private List<String> moviesId;
	
	
	private String createdAt;
	
	
	private int creater;


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getTitle() {
		return title;
	}


	public void setTitle(String title) {
		this.title = title;
	}


	public boolean isStatus() {
		return status;
	}


	public void setStatus(boolean status) {
		this.status = status;
	}


	public String getDescription() {
		return description;
	}


	public void setDescription(String description) {
		this.description = description;
	}


	public List<String> getMoviesId() {
		return moviesId;
	}


	public void setMoviesId(List<String> moviesId) {
		this.moviesId = moviesId;
	}


	public String getCreatedAt() {
		return createdAt;
	}


	public void setCreatedAt(String createdAt) {
		this.createdAt = createdAt;
	}


	public int getCreater() {
		return creater;
	}


	public void setCreater(int creater) {
		this.creater = creater;
	}
	
	
	
	
	


	
	

}
