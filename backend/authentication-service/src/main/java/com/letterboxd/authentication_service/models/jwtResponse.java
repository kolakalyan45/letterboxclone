package com.letterboxd.authentication_service.models;

public class jwtResponse {

	private int id;
	private String jwt;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getJwt() {
		return jwt;
	}
	public void setJwt(String jwt) {
		this.jwt = jwt;
	}
	public jwtResponse() {
		super();
	}
	public jwtResponse(int id, String jwt) {
		super();
		this.id = id;
		this.jwt = jwt;
	}
	
	
}
