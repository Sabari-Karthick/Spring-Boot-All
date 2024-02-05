package com.Batman.controller;

import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.Batman.dto.Employee;

@Controller
public class TestController {
	@GetMapping("/emp_register")
	public String getPage() {
		return "register";
	}

	@PostMapping("/emp_register")
	public String  regiserEmployee(Map<String, Object> map, @ModelAttribute("emp") Employee emp) {
//		 map.put("emp", emp);
		 return "update";
		
		
	}
	@PostMapping("/update")
	public void  update(@ModelAttribute("emp") Employee emp) {
		System.out.println(emp);
		
		
	}

}
