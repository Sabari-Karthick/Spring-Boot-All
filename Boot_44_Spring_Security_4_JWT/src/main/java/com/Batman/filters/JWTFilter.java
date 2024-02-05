package com.Batman.filters;

import java.io.IOException;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.Batman.service.JWT_Util;

@Component
public class JWTFilter extends OncePerRequestFilter{
	
	@Autowired
	private UserDetailsService service;

	
	@Autowired
	private JWT_Util util;
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
         	 final	String jwtHeader = request.getHeader("Authorization");
         	 
         	 String username=null;
         	 String jwt=null;
         	 if(jwtHeader!=null && jwtHeader.startsWith("Bearer ")) {
         		 jwt = jwtHeader.substring(7);
         		 username=util.extractUsername(jwt);
         	 }
         	 if(username !=null && SecurityContextHolder.getContext().getAuthentication()==null)
         	 {
         		  UserDetails userdetails = service.loadUserByUsername(username);
         		  if(util.validateToken(jwt, userdetails))
         		  {
         	 		  UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = new UsernamePasswordAuthenticationToken(userdetails, null,userdetails.getAuthorities()); 
         	 		  usernamePasswordAuthenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
         	 		  SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);
         		  }
         	 }
         	 filterChain.doFilter(request, response);
	}

}
