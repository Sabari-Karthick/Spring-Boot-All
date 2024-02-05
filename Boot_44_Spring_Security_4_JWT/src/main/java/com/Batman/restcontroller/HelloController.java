package com.Batman.restcontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import com.Batman.model.AuthenticationRequest;
import com.Batman.model.AuthenticationResponse;
import com.Batman.service.JWT_Util;

@Controller
public class HelloController {

	@Autowired
	private AuthenticationManager manager;
	
	@Autowired
	private UserDetailsService userDetailsService;
	
	@Autowired
	private JWT_Util util;
	
	
	@GetMapping("/home")
	@ResponseBody
	public String hello() {
		return "Hello";
	}
	
	
	@PostMapping( "/authenticate")
	@ResponseBody
	public ResponseEntity<?> authenticate(@RequestBody AuthenticationRequest request) {
		manager.authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(),request.getPassword()));//standard token used by spring mvc for username, password
		final UserDetails userDetails = userDetailsService.loadUserByUsername(request.getUsername());
		final String generateToken = util.generateToken(userDetails);
		return ResponseEntity.ok(new AuthenticationResponse(generateToken));
	}
}
