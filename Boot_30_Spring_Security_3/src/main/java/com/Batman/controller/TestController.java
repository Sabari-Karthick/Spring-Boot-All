package com.Batman.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class TestController {
 
	@GetMapping("/feed")
	public String getFeed() {
		return "feed.jsp";
	}
	
	@RequestMapping("/home")
	public String getHome() {
		return "home.jsp";
	}
	
	@RequestMapping("/login")
	public String getLogin() {
		return "login.jsp";
	}
	
}
