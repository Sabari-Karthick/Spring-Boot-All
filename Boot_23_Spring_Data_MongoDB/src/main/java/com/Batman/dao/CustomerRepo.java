package com.Batman.dao;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.Batman.documents.Customer;

public interface CustomerRepo extends MongoRepository<Customer, String> {
  List<Customer> findByCaddr(String caddr);
  List<Customer> findByCnoIn(List<Integer> numbers);
}
