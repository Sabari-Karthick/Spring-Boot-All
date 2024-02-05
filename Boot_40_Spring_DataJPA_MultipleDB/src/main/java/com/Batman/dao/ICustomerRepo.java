package com.Batman.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Batman.model.customer.Customer;

public interface ICustomerRepo extends JpaRepository<Customer, Integer> {

}
