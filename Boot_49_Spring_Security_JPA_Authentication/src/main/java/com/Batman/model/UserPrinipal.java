package com.Batman.model;

import java.util.Collection;
import java.util.stream.Collectors;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

public class UserPrinipal implements UserDetails{
	
	private static final long serialVersionUID = 1L;
	
	private com.Batman.model.UserDetails userDetails;
	
	public UserPrinipal(com.Batman.model.UserDetails user) 
	{
		this.userDetails = user;
	}
	

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return userDetails.getRoles()
				.stream()
	            .map(SimpleGrantedAuthority::new)
	            .collect(Collectors.toSet());
	}


	@Override
	public String getPassword() {
		return userDetails.getPwd();
	}

	@Override
	public String getUsername() {
		return userDetails.getUname();
	}

	@Override
	public boolean isAccountNonExpired() {
		return true;
	}

	@Override
	public boolean isAccountNonLocked() {
		return true;
	}

	@Override
	public boolean isCredentialsNonExpired() {
		return true;
	}

	@Override
	public boolean isEnabled() {
		return  true;
	}

}
