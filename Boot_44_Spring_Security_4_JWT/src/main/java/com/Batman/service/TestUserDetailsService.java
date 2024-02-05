package com.Batman.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.Batman.configuration.UserPrincipal;
import com.Batman.model.User;
import com.Batman.repo.UserRepository;

@Service
public class TestUserDetailsService implements UserDetailsService{

	
	@Autowired
	private UserRepository repository;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		User findByusername = repository.findByusername(username);
		if(findByusername == null) {
			throw new UsernameNotFoundException("No user Found");
		}
		return new UserPrincipal(findByusername);
	}

}
