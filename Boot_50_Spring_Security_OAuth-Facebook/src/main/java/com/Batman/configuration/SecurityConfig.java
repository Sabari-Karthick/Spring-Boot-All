package com.Batman.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
		
		
		http.authorizeHttpRequests()
		.antMatchers("/","/home","/login").permitAll()
		.antMatchers( "/oauth2/**" ).permitAll()
		.anyRequest().authenticated()
		.and().oauth2Login().authorizationEndpoint().baseUri("/oauth2/authorize").and().defaultSuccessUrl("/after");//to trigger the authentication process
		
//		.and()
//        .userInfoEndpoint().userService(oAuth2UserService)
//        .and()
//        .successHandler(oauthSuccessHandler)
		
		return http.build();
		
	}

}
