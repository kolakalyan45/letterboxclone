package com.letterboxd.movie_service.watchlist.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class MyFilter {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http, EntryRequest entryRequest) throws Exception {
        return http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        
                        .requestMatchers("/api/movies/watchlist/getall/**", "/api/movie/**").permitAll()
                        .requestMatchers("/api/movies/watchlist/**").hasRole("USER")
                        .anyRequest().authenticated()
                )
                .addFilterBefore(entryRequest, UsernamePasswordAuthenticationFilter.class)
                .build();
    }

   
    @Bean
    public EntryRequest entryRequest(authProxy authProxy) {
        return new EntryRequest(authProxy);
    }
}
