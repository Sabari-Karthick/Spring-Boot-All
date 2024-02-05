package com.Batman.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Batman.model.UserDetails;

public interface IUserRepository extends JpaRepository<UserDetails, Integer>{
           UserDetails findByUname(String username);
}
