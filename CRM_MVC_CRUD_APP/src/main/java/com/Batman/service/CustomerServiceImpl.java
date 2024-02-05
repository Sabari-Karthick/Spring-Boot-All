package com.Batman.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Batman.dao.ICustomerRepo;
import com.Batman.model.Customer;
@Service
public class CustomerServiceImpl implements ICustomerService {

	@Autowired
	private ICustomerRepo repo;
	
	@Override
	public List<Customer> getAllCustomer() {
		return repo.findAll();
	}

	@Override
	public String addCustomer(Customer customer) {
		if(customer.getId().equals("")) {
		customer.setId(null);
		}
          repo.save(customer);
		return "success";
	}

	@Override
	public Optional<Customer> findCustomerByID(String customerID) {
		return repo.findById(customerID);
	}

	@Override
	public void deleteCustomerById(String customerID) {
  repo.deleteById(customerID);		
	}



}
