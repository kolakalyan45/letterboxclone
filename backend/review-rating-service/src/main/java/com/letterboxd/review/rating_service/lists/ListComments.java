package com.letterboxd.review.rating_service.lists;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class ListComments {
	
	
	@Id
	@GeneratedValue(strategy =  GenerationType.IDENTITY)
	private int id;
	
	private int listId;
	
	@OneToMany
	private List<LComment> allcomments;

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

	public List<LComment> getAllcomments() {
		return allcomments;
	}

	public void setAllcomments(List<LComment> allcomments) {
		this.allcomments = allcomments;
	}

	
	
	
	
	
	

}
