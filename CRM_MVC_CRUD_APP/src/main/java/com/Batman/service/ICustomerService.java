package com.Batman.service;

import java.util.List;
import java.util.Optional;

import com.Batman.model.Customer;

public interface ICustomerService {
   List<Customer> getAllCustomer();
   String addCustomer(Customer customer);
   Optional<Customer> findCustomerByID(String customerID);
   void deleteCustomerById(String customerID);
}
