package com.Batman.restcontroller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class UserRestController {
	@GetMapping("/")
	public String welcome() {
		return "<h1>Welcome to RCB Family</h1>";
	}

	@GetMapping("/admin")
	public String adminProcess() {
		return "<h1>Welcome Admin</h1>";
	}

	@GetMapping("/user")
	public String userProcess() {
		return "<h1>Welcome User</h1>";
	}
}