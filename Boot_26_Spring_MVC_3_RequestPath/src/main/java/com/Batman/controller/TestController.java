package com.Batman.controller;

import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class TestController {
	
	 @RequestMapping(value = "/",method = RequestMethod.GET)    
		public String showHome() {
			return "home";
		}
	    
	
	
    @RequestMapping(value = "/Report",method = RequestMethod.GET)
	public String showReport(Map<String, Object> model) {
		model.put("report", "Funda");
		return "result";
	}
    @RequestMapping(value = "/Report",method = RequestMethod.POST)
	public String showReports(Map<String, Object> model) {
		model.put("report", "Funda Post");
		return "result";
	}
	
    @RequestMapping(value = "/report",method = RequestMethod.GET)
	public String showreport(Map<String, Object> model) {
    	model.put("report", "Funda..");
		return "result";
	}
	
}
