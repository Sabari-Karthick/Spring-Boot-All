package com.Batman.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity // to use our web security configuration not the default one
public class SecurityConfig {

	
	
	@Bean
	public SecurityFilterChain securityFilter(HttpSecurity http) throws Exception {
		
		
		http.authorizeHttpRequests(
				request -> request.antMatchers("/bank/","/bank/about","/login")
				.permitAll()
				.anyRequest()
				.authenticated())
		        .formLogin();
		
		
		
		return http.build();

	}

}
