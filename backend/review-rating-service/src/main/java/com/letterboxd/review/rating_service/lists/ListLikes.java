package com.letterboxd.review.rating_service.lists;

import java.util.List;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class ListLikes {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	private int listId;
	
	
	@ElementCollection
	private List<Integer> likedUsers;


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public int getListId() {
		return listId;
	}


	public void setListId(int listId) {
		this.listId = listId;
	}


	public List<Integer> getLikedUsers() {
		return likedUsers;
	}


	public void setLikedUsers(List<Integer> likedUsers) {
		this.likedUsers = likedUsers;
	}

	
	
}
