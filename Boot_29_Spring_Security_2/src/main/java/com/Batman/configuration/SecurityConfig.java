package com.Batman.configuration;

import org.springframework.beans.factory.annotation.Autowired;

//import java.util.ArrayList;
//import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
//import org.springframework.security.core.authority.SimpleGrantedAuthority;
//import org.springframework.security.core.userdetails.User;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
// import org.springframework.security.crypto.password.NoOpPasswordEncoder;

/**
 * @author karthick
 * 
 * to get all the configuration features we nned to extend websecurityconfigureradapter 
 * 
 *
 */
@SuppressWarnings("deprecation")
@Configuration
@EnableWebSecurity
public class SecurityConfig extends WebSecurityConfigurerAdapter{
	@Autowired
	private UserDetailsService userDetailsService;

//	@Bean
//	@Override
//	protected UserDetailsService userDetailsService() {//this service will give the user details
//	  
//		List<SimpleGrantedAuthority> authorities = new ArrayList<>();
//
//		authorities.add(new SimpleGrantedAuthority("ROLE_USER"));
//		List<UserDetails> users = new ArrayList<UserDetails>();//userdetails is an inbuilt class that have the user details
//		users.add(User.withDefaultPasswordEncoder().username("virat").password("king").authorities(authorities).build());
//		users.add(User.withDefaultPasswordEncoder().username("dhoni").password("thala").authorities(authorities).build());
//		
//		return new InMemoryUserDetailsManager(users);
// 	}
//	
 //-> we need a authentication provide:
	
	@Bean
	public AuthenticationProvider getAuthProvieder() {
		 DaoAuthenticationProvider provider = new DaoAuthenticationProvider();//mentions daoauthntication means using database
		//here thhe configuration needs a service that will get the details from the dao details and that service is the userdetails service
		provider.setUserDetailsService(userDetailsService);
		//provider.setPasswordEncoder(NoOpPasswordEncoder.getInstance());
		provider.setPasswordEncoder(new BCryptPasswordEncoder());
		return provider;
	}
	
}
