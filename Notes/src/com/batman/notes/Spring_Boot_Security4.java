package com.batman.notes;

/**
 * 
 *  => There is no direct provision to work with SpringData JPA or Spring ORM based authentication info provider, 
 *                     so we need to implement most of the logic manually as we do in other spring boot layer apps by taking seperate repository interfaces, service classes,model classes etc.... 
 *                     
 *  eg: auth.inMemoryAuthentication(), auth.jdbcAuthentication() like this there  is no direct template to work with SpringDataJPA(ORM) based authentication provider.
 * 
 * 
 * formpage ----> DS ----> Controller ----pwd----> Service --EncodedPwd----> Repository ------> DB S/w 
 *                         (Security)
 * 
 * 
 * 
 * 
 * 
 * => Security Config class sends the data to loadUserByUsername(String username) method of UserDetailsService class.
 * 
 *  => Here we need to configure service class that implements an inbuilt spring security supplied interface called "org.springframework.security.core.userdetails.UserDetailsService". 
 *  => When we give /login+POST request to spring security app, the security config class sends the request to loadUserByUsername() method of the above service class. 
 *  => loadUserByUsername() method would return "org.springframework.security.core.userdetails.User" object that implments "org.springframework.security.core.userdetails.UserDetails" which holds the current user logged in details like username,password,roles etc.
 *  => org.springframework.security.core.userdetails.User will be given to SecurityConfig class for validation/verifcation purpose. 
 *  => if the verification is succesfull it keeps the login details in "HttpSession" and show defaultSuccessUrl page otherwise it displays "loginerror" page.
 *
 *
 *
 *  1. Different URLS 
 *      /login + GET => To show default form based authentication login page. 
 *      /login + POST => To process default form based authentication login page submission. 
 *      /login?error + 401 status code => if authentication failed 
 *      <url> +403 status code => if authorization fails 
 *      /login?logout => default logout success url
 */
public class Spring_Boot_Security4 {

}
