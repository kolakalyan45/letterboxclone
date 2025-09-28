package com.letterboxd.review.rating_service.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;
import com.letterboxd.review.rating_service.proxy.AuthProxy;
import java.io.IOException;
import java.util.List;
import java.util.Map;


public class MyFilter extends OncePerRequestFilter {

    private final AuthProxy authProxy;

    public MyFilter(AuthProxy authProxy) {
        this.authProxy = authProxy;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        try {
        	System.err.println("hi this is excuting");
            String bearerToken = request.getHeader("Authorization");

         
            if (bearerToken == null || !bearerToken.startsWith("Bearer ")) {
                filterChain.doFilter(request, response); 
                return;
            }

            String jwtToken = bearerToken.substring(7);

            if (!authProxy.validateToken(jwtToken)) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.getWriter().write("Invalid JWT token");
                return;
            }

       
            Map<String, Object> payload = authProxy.extractPayloadMethod(jwtToken);

            String role = (String) payload.get("role");
            String email = (String) payload.get("sub");
            String userId = (String) payload.get("userId");
        
            System.out.println(userId);
       
            List<GrantedAuthority> authorities = List.of(new SimpleGrantedAuthority("ROLE_" + role));

            
            UsernamePasswordAuthenticationToken authToken =
                    new UsernamePasswordAuthenticationToken(email, null, authorities);
            SecurityContextHolder.getContext().setAuthentication(authToken);

            request.setAttribute("userId",Integer.valueOf(userId));

            filterChain.doFilter(request, response);
               
        } catch (Exception e) {
            e.printStackTrace();
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            response.getWriter().write("Filter Exception: " + e.getMessage());
        }
    }
}
