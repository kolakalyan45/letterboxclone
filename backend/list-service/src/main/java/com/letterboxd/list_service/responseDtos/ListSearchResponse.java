package com.letterboxd.list_service.responseDtos;

import java.util.List;

public class ListSearchResponse {

	private String userName;
	
	private String userProfileurl;
	
	private int totallikes;
	
	private List<String> top5imgs;
	
	private int listId;
	
	private int totalfilms;

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getUserProfileurl() {
		return userProfileurl;
	}

	public void setUserProfileurl(String userProfileurl) {
		this.userProfileurl = userProfileurl;
	}

	public int getTotallikes() {
		return totallikes;
	}

	public void setTotallikes(int totallikes) {
		this.totallikes = totallikes;
	}

	public List<String> getTop5imgs() {
		return top5imgs;
	}

	public void setTop5imgs(List<String> top5imgs) {
		this.top5imgs = top5imgs;
	}

	public int getListId() {
		return listId;
	}

	public void setListId(int listId) {
		this.listId = listId;
	}

	public int getTotalfilms() {
		return totalfilms;
	}

	public void setTotalfilms(int totalfilms) {
		this.totalfilms = totalfilms;
	}
	
	
}
