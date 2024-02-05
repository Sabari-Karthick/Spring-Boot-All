package com.Batman.service;

import org.springframework.security.core.userdetails.UserDetailsService;

import com.Batman.model.UserDetails;

public interface IUserDetailsService extends UserDetailsService{
	public String regsiter(UserDetails details);
}
