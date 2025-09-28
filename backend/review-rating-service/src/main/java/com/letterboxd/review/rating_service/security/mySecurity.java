package com.letterboxd.review.rating_service.security;

import com.letterboxd.review.rating_service.proxy.AuthProxy;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class mySecurity {

    private final AuthProxy authProxy;

    public mySecurity(AuthProxy authProxy) {
        this.authProxy = authProxy;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(HttpMethod.GET, "/**").permitAll() // Public GET
                .requestMatchers(HttpMethod.POST, "/**").hasRole("USER")
                .requestMatchers(HttpMethod.PUT, "/**").hasRole("USER")
                .requestMatchers(HttpMethod.DELETE, "/**").hasRole("USER")
                .anyRequest().authenticated()
            )
            .addFilterBefore(new MyFilter(authProxy), UsernamePasswordAuthenticationFilter.class)
            .build();
    }
}
