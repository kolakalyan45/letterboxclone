package com.letterboxd.authentication_service.Security;

import java.net.http.HttpRequest;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import jakarta.servlet.Filter;
import jakarta.servlet.http.HttpServletRequest;

@Configuration
@EnableWebSecurity
public class mySecurityChain  {

	myUserDetailsService myUserDetailsService;
	
	public mySecurityChain(com.letterboxd.authentication_service.Security.myUserDetailsService myUserDetailsService) {
		super();
		this.myUserDetailsService = myUserDetailsService;
	}

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity httpRequest) throws Exception {
		
		httpRequest
		.csrf(csr -> csr.disable())
		.authorizeHttpRequests(auth -> auth
				.requestMatchers("/*","/**").permitAll())
		.authenticationProvider(daoAuthenticationProvider())
		.httpBasic();
		
		return httpRequest.build();
	}
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration congi) throws Exception {
		return congi.getAuthenticationManager();
	}
	
	public DaoAuthenticationProvider daoAuthenticationProvider() {
		DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider();
		daoAuthenticationProvider.setPasswordEncoder(passwordEncoder());
		daoAuthenticationProvider.setUserDetailsService(myUserDetailsService);
		return daoAuthenticationProvider;
	}


}
