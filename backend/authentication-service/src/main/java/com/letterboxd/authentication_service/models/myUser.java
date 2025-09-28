package com.letterboxd.authentication_service.models;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.UniqueConstraint;

@Entity
public class myUser {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Column(unique = true)
	private String email;
	
	private String password;
	
	private boolean access;
	
	private String role;
	
	private LocalDateTime timeanddate;
	
	@Column(unique = true)
	private String userName;

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public boolean isAccess() {
		return access;
	}

	public void setAccess(boolean access) {
		this.access = access;
	}

	public myUser(int id, String email, String password, boolean access) {
		super();
		this.id = id;
		this.email = email;
		this.password = password;
		this.access = access;
	}

	public myUser() {
		super();
	}

	public LocalDateTime getTimeanddate() {
		return timeanddate;
	}

	public void setTimeanddate(LocalDateTime timeanddate) {
		this.timeanddate = timeanddate;
	}
	
	
	
	
}
