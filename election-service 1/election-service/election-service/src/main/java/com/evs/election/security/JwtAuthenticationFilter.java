package com.evs.election.security;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.ws.rs.core.SecurityContext;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException 
    {
    	
    	if(request.getRequestURI().equals("/api/evs/party/getall") ||request.getRequestURI().equals("/api/candidates/addcandidate") ||request.getRequestURI().equals("/api/evs/election/getall"))
    	{
    		filterChain.doFilter(request, response);
    		return;
    	}
    	
    	System.err.println("inside the filter");
       String header = request.getHeader("Authorization");
       
       if(header!=null &&  header.startsWith("Bearer"))
       {
    	   String token =header.substring(7);
    	   
    	   Claims claims = jwtUtil.validateJwtToken(token);
    	   
    	   if(claims==null)
    	   {
    		   throw new RuntimeException("token validation failed");
    	   }
    	   
    	   List<GrantedAuthority> authorities = jwtUtil.getAuthoritiesFromClaims(claims);
    	   
    	   UserDetails userDetails= new User(claims.getSubject(),"",authorities);
    	   System.err.println("the authorities are : "+authorities);
    	   SecurityContextHolder.getContext().setAuthentication(new UsernamePasswordAuthenticationToken(userDetails,null,authorities));
    	   System.err.println("set the authentication instance in security context");
    	   
       }
       else {
    	   throw new RuntimeException("Please Login and Get the token");
       }
    	
    	
        filterChain.doFilter(request, response);
    }
}

