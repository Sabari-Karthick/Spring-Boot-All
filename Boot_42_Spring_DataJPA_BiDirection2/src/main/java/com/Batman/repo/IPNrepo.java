package com.Batman.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Batman.model.PhoneNumber;

public interface IPNrepo extends JpaRepository<PhoneNumber, Long>{
    Optional<PhoneNumber> findByContactID(Long Id);
}
