package com.letterboxd.api_gateway;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.reactive.CorsWebFilter;
import org.springframework.web.cors.reactive.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
public class Routconfig {

    @Bean
    public RouteLocator routeLocator(RouteLocatorBuilder routeBuilder) {
        return routeBuilder.routes()
                .route(r -> r.path("/api/auth/**")
                        .uri("lb://AUTHENTICATION-SERVICE"))
                .build();
    }
    
   
   
  

}
