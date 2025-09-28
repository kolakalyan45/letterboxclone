package com.letterboxd.authentication_service.Security;

import java.util.Optional;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.letterboxd.authentication_service.models.myUser;
import com.letterboxd.authentication_service.repos.myUserRepo;


@Service
public class myUserDetailsService implements UserDetailsService {
  
	myUserRepo myUserRepo;
	

	public myUserDetailsService(com.letterboxd.authentication_service.repos.myUserRepo myUserRepo) {
		super();
		this.myUserRepo = myUserRepo;
	}


	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
	   
		return myUserRepo.findByemail(username)
		        .map(myUserDetails::new)
		        .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

	}

}
