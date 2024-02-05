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
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;


@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	@Autowired
	private UserDetailsService service;
	
	@Autowired
	private BCryptPasswordEncoder encoder;

	@Bean
	public AuthenticationProvider getAuthenticationProvider() {
		DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider();
		daoAuthenticationProvider.setUserDetailsService(service);
		daoAuthenticationProvider.setPasswordEncoder(encoder);
		return daoAuthenticationProvider;
	}
	



	
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		
		http.authorizeHttpRequests()
		.antMatchers("/user/register","/user/login","/bank/").permitAll()
		.antMatchers("/bank/offers").authenticated()
		.antMatchers("/bank/balance").hasAnyAuthority("CUSTOMER","MANAGER")
		.antMatchers("/bank/loanApprove").hasAuthority("MANAGER")
		.anyRequest().authenticated()
		.and()
		.formLogin()
		.defaultSuccessUrl("/bank/",true)// to home by having a session
		.loginPage("/user/login")//to get the login page
		.loginProcessingUrl("/login")//the post request url
		.failureUrl("/user/login?error")
		.and()
		.rememberMe()
		.and()
		.logout().logoutRequestMatcher(new AntPathRequestMatcher("/signout")).invalidateHttpSession(true).clearAuthentication(true)
		.logoutSuccessUrl("/user/login?logout")//these variables like logout,error are not to be changed
		.and()
		.exceptionHandling().accessDeniedPage("/bank/denied")
		.and()
		.sessionManagement().maximumSessions(3).maxSessionsPreventsLogin(true);
		
		
		
		
		return http.build();
	}
	
	
}
