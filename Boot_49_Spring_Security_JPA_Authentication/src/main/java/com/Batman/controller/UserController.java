package com.Batman.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.Batman.model.UserDetails;
import com.Batman.service.IUserDetailsService;

@Controller
@RequestMapping("/user")
public class UserController {

	@Autowired
	private IUserDetailsService service;

	@GetMapping("/register")
	public String showRegistrationPage(@ModelAttribute("userInfo") UserDetails details) {

		return "userdetails";
	}

	@PostMapping("/register")
	public String registerUser(@ModelAttribute("userInfo") UserDetails details, Map<String, Object> map) {

		String resultMsg = service.regsiter(details);
		map.put("message", resultMsg);
		return "user_registerd_success";
	}
	
	 @GetMapping("/login")
	    public String getLogin() {
	    	return "custom_login";
	    }
}
