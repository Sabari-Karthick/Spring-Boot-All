package com.Batman.controller;

import java.util.Map;
import java.util.Random;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/bank")
public class BankController {
	@GetMapping("/")
	public String showHome() {
		return "home";
	}

	@GetMapping("/offers")
	public String showOffers() {
		return "offers";
	}

	@GetMapping("/balance")
	public String checkBalance(Map<String, Integer> model) {
		model.put("balance_amt", new Random().nextInt(100000));
		return "show_balance";
	}

	@GetMapping("/loanApprove")
	public String approveLoan(Map<String, Integer> model) {
		model.put("amount", new Random().nextInt(100000));
		return "loan";
	}

	@GetMapping("/denied")
	public String accessDenied(Map<String, String> model) {
		model.put("username", SecurityContextHolder.getContext().getAuthentication().getName());
		return "access_denied";
	}
}
