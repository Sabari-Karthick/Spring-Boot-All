package com.Batman.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class SecurityController {
  
	
	@RequestMapping("/")
	public String getHome() {
		return "<h1>Welcome</h1>";
	}
	
	
	@GetMapping("/user")
	public String getUserInterface() {
		return("<h1>Welcome User</h1>");
	}
	
	
	@GetMapping("/admin")
	public String getAdminInterface() {
		return("<h1>Welcome Admin</h1>");
	}
	
}
