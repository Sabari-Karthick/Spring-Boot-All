package com.Batman.configurations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	
	
	@Autowired
	public void authorize(AuthenticationManagerBuilder auth) throws Exception {
		auth.inMemoryAuthentication().withUser("Saradha").password("{noop}SK").roles("CUSTOMER");//{noop} -> no encoded password
		auth.inMemoryAuthentication().withUser("SK").password("{noop}Saradha").roles("MANAGER");
	}
	
	 @Bean
	  public SecurityFilterChain configure(HttpSecurity http) throws Exception {
		  http.authorizeHttpRequests()
		  .antMatchers("/").permitAll()
		  .antMatchers("/offers").authenticated()//just user-name password enough
		  .antMatchers("/balance").hasAnyRole("CUSTOMER","MANAGER")
		  .antMatchers("/loanApprove").hasRole("MANAGER")
		  .anyRequest().authenticated()
		  .and()
		  .csrf().disable()
		  .formLogin()
		  .and()
		  .exceptionHandling().accessDeniedPage("/denied")
//		  .and()
//		  .rememberMe()
		  .and()
		  .logout()
		  .and().sessionManagement().maximumSessions(2).maxSessionsPreventsLogin(true);//To prevent from login more than two session
		  
		  
		  return http.build();
	  }
}
