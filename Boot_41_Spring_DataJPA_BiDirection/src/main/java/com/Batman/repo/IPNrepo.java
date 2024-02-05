package com.Batman.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Batman.model.PhoneNumber;

public interface IPNrepo extends JpaRepository<PhoneNumber, Long>{

}
