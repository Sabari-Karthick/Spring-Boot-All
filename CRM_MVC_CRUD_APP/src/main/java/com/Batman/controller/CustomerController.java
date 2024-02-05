package com.Batman.controller;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.Batman.model.Customer;
import com.Batman.service.ICustomerService;

@Controller
@RequestMapping("/customer")
public class CustomerController {
	
    @Autowired
	private ICustomerService service;
	
	@GetMapping("/list")
	public String listCustomer(Map<String, Object> model) {
		List<Customer> list = service.getAllCustomer();
		model.put("customers",list );
		return "customer-list";
	}
	
	@GetMapping("/showForm")
	public String getAddPage(Map<String, Object> model) {
		Customer customer = new Customer();
		model.put("customer", customer);
		return "customer-form";//this form is a model attribute form so it needs dummy object
	}
	
	@PostMapping("/saveCustomer")
	public String addCustomer(@ModelAttribute("customer") Customer customer) {
		service.addCustomer(customer);
		return "redirect:./list";
	}
	
	@GetMapping("/showFormForUpdate")
	public String getUpdateForm(Map<String, Object> model, @RequestParam String customerId) {
		String id = new String(Base64.getDecoder().decode(customerId), StandardCharsets.UTF_8);

		Optional<Customer> customerByID = service.findCustomerByID(id);
		model.put("customer", customerByID);
		return "customer-form";
	}
	@GetMapping("/showFormForDelete")
	public String deleteCustomer( @RequestParam String customerId) {
		String id = new String(Base64.getDecoder().decode(customerId), StandardCharsets.UTF_8);
 service.deleteCustomerById(id);
		return "redirect:./list";
	}
	
}
