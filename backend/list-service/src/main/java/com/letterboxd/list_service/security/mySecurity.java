package com.letterboxd.list_service.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.letterboxd.list_service.proxy.authProxy;
 
@Configuration
@EnableWebSecurity
public class mySecurity {

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http, myFilter myFilter) throws Exception {
	    return http
	        .csrf(csrf -> csrf.disable())
	        .authorizeHttpRequests(auth -> auth
	            .requestMatchers("/api/list/get/*","/api/list/get").permitAll()
	            .requestMatchers("/api/list/**").hasRole("USER")
	            .anyRequest().authenticated()
	        )
	        .addFilterBefore(myFilter, UsernamePasswordAuthenticationFilter.class)
	        .build();
	}



    @Bean
    public myFilter myFilter(authProxy authProxy) {
        return new myFilter(authProxy);
    }
}
