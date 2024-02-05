package com.Batman.configurations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class TestConfig  {
	@Autowired
	private UserDetailsService service;

	@Bean
	public AuthenticationProvider getAuthenticationProvider() {
		DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
		provider.setUserDetailsService(service);
		provider.setPasswordEncoder(new BCryptPasswordEncoder());
		
		return provider;
	}
	
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception  {
	    http
	    .authorizeRequests()
	    .antMatchers("/feed").permitAll()
	    .anyRequest().authenticated()
	    .and()
	    .formLogin().loginPage("/login").defaultSuccessUrl("/home")
	    .permitAll()
	    .and()
	    .logout().invalidateHttpSession(true).clearAuthentication(true)
	    .logoutUrl("/logout")
	    .logoutSuccessUrl("/login?logout=true")
	    .permitAll()
	    .and()
	    .csrf()
	    .disable();
	   
	    
		
		
	    return http.build();
	}
	
}
