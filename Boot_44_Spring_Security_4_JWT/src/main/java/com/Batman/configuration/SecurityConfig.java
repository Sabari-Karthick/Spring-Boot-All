package com.Batman.configuration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.Batman.filters.JWTFilter;
import com.Batman.service.TestUserDetailsService;

@EnableWebSecurity
@Configuration
public class SecurityConfig {
	
	@Autowired
	private JWTFilter jwtFilter;
	
	
	@Autowired
	private TestUserDetailsService service;
	
	
	
	@Bean
	public DaoAuthenticationProvider provider() {
		DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
		provider.setUserDetailsService(service);
		provider.setPasswordEncoder(new BCryptPasswordEncoder());
		return provider;
		
	}
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {


		http
		  .authorizeRequests()
		  .antMatchers("/authenticate").permitAll()
		  .anyRequest().authenticated()
		  .and()
		  .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS)//to not create a session
		  .and()
		  .csrf().disable();//cross site request forgery - a cyber attack
		
		http.addFilterBefore(jwtFilter,UsernamePasswordAuthenticationFilter.class);//to call the jwt filter before the usernamepasswordauthenticationfilter
		return http.build();
	}
	 
	@Bean
	public AuthenticationManager manager(AuthenticationConfiguration configuration) throws Exception {
		return configuration.getAuthenticationManager();
	}
	

}
