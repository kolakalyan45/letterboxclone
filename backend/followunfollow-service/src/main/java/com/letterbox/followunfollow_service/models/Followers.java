package com.letterbox.followunfollow_service.models;

import java.util.List;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Followers {

	@Id
	@GeneratedValue(strategy =  GenerationType.IDENTITY)
	private int id;
	
	private int userId;
	
	@ElementCollection
	private List<Integer> followerslist;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public List<Integer> getFollowerslist() {
		return followerslist;
	}

	public void setFollowerslist(List<Integer> followerslist) {
		this.followerslist = followerslist;
	}
	
	
}
