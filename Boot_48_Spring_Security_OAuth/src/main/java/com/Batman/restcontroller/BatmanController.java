package com.Batman.restcontroller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BatmanController {
	
	@RequestMapping("/bat")
	public String batman() {
		return "I AM Batman";
	}

}
