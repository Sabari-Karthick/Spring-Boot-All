package com.Batman.dao;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.Batman.model.Customer;

public interface ICustomerRepo extends MongoRepository<Customer	, String>{

}
