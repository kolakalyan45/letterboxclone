package com.letterboxd.authentication_service.Security;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.letterboxd.authentication_service.models.myUser;

public class myUserDetails  implements UserDetails {

	
	myUser myUser;
	
	
	public myUserDetails(com.letterboxd.authentication_service.models.myUser myUser) {
		super();
		this.myUser = myUser;
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
	 List<GrantedAuthority> liste = new ArrayList<>();
	 liste.add(new SimpleGrantedAuthority("ROLE_"+myUser.getRole()));
		return liste;
	}

	@Override
	public String getPassword() {
		// TODO Auto-generated method stub
		return myUser.getPassword();
	}

	@Override
	public String getUsername() {
		// TODO Auto-generated method stub
		return myUser.getEmail();
	}

	public myUserDetails() {
		super();
	}

	@Override
	public boolean isAccountNonLocked() {
		// TODO Auto-generated method stub
		return myUser.isAccess();
	}
	
	

	
}
