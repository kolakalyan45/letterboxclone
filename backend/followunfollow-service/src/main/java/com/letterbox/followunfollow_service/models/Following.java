package com.letterbox.followunfollow_service.models;

import java.util.List;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
public class Following {

	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	private int userId;
	
	
	@ElementCollection
	private List<Integer> followingids;

	

	public int getUserId() {
		return userId;
	}


	public void setUserId(int userId) {
		this.userId = userId;
	}


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public List<Integer> getFollowingids() {
		return followingids;
	}


	public void setFollowingids(List<Integer> followingids) {
		this.followingids = followingids;
	}
	
	
}
