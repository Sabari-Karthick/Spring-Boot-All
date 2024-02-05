package com.Batman.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.Batman.configurations.UserPrincipal;
import com.Batman.model.User;
import com.Batman.repo.UserRepository;

@Service
public class MyUserDetailsService implements UserDetailsService{
	@Autowired
	private UserRepository repo;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		User user = repo.findByusername(username);
		if(user==null) {
			throw new UsernameNotFoundException("Poda Punda");
		}
		return new UserPrincipal(user);
	}

}
