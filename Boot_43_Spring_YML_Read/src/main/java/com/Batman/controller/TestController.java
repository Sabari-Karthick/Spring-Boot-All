package com.Batman.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.Batman.constants.AppConstants;
import com.Batman.props.DemoCongigProps;

@Controller
@RequestMapping("/api/test")
public class TestController {
	
	@Autowired
	private DemoCongigProps props;
	
	@GetMapping("/hero")
	@ResponseBody
	public String getHero() {

		return props.getProperties().get(AppConstants.hero);
	}
	@GetMapping("/heroine")
	@ResponseBody
	public String getHeroine() {
		return props.getProperties().get(AppConstants.heroine);
	}

}
