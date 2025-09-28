package com.letterboxd.review.rating_service.proxy;

import org.springframework.stereotype.Component;

@Component
public class userDetailsDto {
	
	private int userId;

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public void userDetails(int userId) {
		this.userId = userId;
	}
	
	

}
