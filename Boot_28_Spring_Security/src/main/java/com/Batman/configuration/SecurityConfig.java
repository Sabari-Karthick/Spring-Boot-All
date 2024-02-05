package com.Batman.configuration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@SuppressWarnings("deprecation")
@EnableWebSecurity
public class SecurityConfig extends WebSecurityConfigurerAdapter {//to configure we need to extend websecurityconfigureadapter

	@Autowired
	 private UserDetailsService userDetailsService;
	
	@Override
	protected void configure(AuthenticationManagerBuilder auth) throws Exception {//tells how to authorize
		auth.userDetailsService(userDetailsService);
		
	}
	
	@Override
		protected void configure(HttpSecurity http) throws Exception {//tells to whom to authorize
		http.authorizeHttpRequests()
		     .antMatchers("/admin").hasRole("admin")
		     .antMatchers("/user").hasRole("user")
		     .antMatchers("/").permitAll()
		     .and().formLogin();
		}
	  @Bean
	  public PasswordEncoder getpasswordEncoder() {
		  return NoOpPasswordEncoder.getInstance();
	  }
	
}
