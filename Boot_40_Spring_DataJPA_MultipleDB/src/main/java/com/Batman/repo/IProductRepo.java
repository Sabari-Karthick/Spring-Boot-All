package com.Batman.repo;

import org.springframework.data.jpa.repository.JpaRepository;


public interface IProductRepo extends JpaRepository<com.Batman.model.product.Product, Integer> {

}
