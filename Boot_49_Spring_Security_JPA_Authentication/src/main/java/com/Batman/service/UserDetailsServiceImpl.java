package com.Batman.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.Batman.model.UserPrinipal;
import com.Batman.repository.IUserRepository;


@Service
public class UserDetailsServiceImpl implements IUserDetailsService{

	
	@Autowired
	private IUserRepository repository;
	
	@Autowired
	private BCryptPasswordEncoder encoder;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		com.Batman.model.UserDetails details = repository.findByUname(username);
		if(details==null) {
			throw new UsernameNotFoundException("User not available");
		}
		return new UserPrinipal(details);
		
	}  

	@Override
	public String regsiter(com.Batman.model.UserDetails details) {
		
		details.setPwd(encoder.encode(details.getPwd()));
		return "User is registered with ID:: "+repository.save(details).getUid();
		
	}

}
