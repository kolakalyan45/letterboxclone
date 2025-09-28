package com.letterboxd.list_service.security;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException.Unauthorized;
import org.springframework.web.filter.OncePerRequestFilter;

import com.letterboxd.list_service.proxy.authProxy;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.ws.rs.core.SecurityContext;


@Component
public class myFilter extends OncePerRequestFilter {
	
	authProxy authProxy;
	
	public myFilter(com.letterboxd.list_service.proxy.authProxy authProxy) {
		super();
		this.authProxy = authProxy;
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
	        throws ServletException, IOException {

	 System.err.println("dofilter internal");

	    try {
	    
	       String bearerToken = request.getHeader("Authorization");
	       String jwtToken = bearerToken.substring(7);
	       if(!authProxy.validateToken(jwtToken)) {
	    	   response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
	    	   response.getWriter().write("jwt token is not validate");
	    	   return;
	    	   }
	      
			Map<String, Object> payload = authProxy.extractPayloadMethod(jwtToken);
			
		
			String role = (String) payload.get("role");
			List<GrantedAuthority> authorities = List.of(new SimpleGrantedAuthority("ROLE_"+role));
			String email = (String) payload.get("sub");
			
			UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(email, null, authorities);
	       SecurityContextHolder.getContext().setAuthentication(auth);
	
	       filterChain.doFilter(request, response);
	      
	    } catch (Exception e) {
	        e.printStackTrace();
	        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
	        response.getWriter().write("Filter Exception: " + e.getMessage());
	    }
	}


	@Override
	protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
	    String path = request.getRequestURI();
	    return path.startsWith("/api/movies/watchlist/getall") || path.startsWith("/api/movie/");
	}



}
