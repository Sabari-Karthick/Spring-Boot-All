package com.Batman.configuration;


import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	
	@Autowired
	private DataSource dataSource;
	
	@Autowired // -> to inject the authentication manager builder which is provide by the spring boot
	public void jdbcAuthentication(AuthenticationManagerBuilder builder) throws Exception {
		builder
		   .jdbcAuthentication()
		   .passwordEncoder(new BCryptPasswordEncoder())
		   .dataSource(dataSource)
		   .usersByUsernameQuery("select username,password,enabled from user3 where username = ?")
		   .authoritiesByUsernameQuery("select username,authority from authorities where username = ?");
	}
	
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
		
		
		http.authorizeHttpRequests(
				request->request.antMatchers("/api/").permitAll()
				.antMatchers("/api/admin/").hasRole("admin")
				.antMatchers("/api/user/").hasRole("user")
				.anyRequest().authenticated())
		        .formLogin();
		
		
		return http.build();
	}
}
