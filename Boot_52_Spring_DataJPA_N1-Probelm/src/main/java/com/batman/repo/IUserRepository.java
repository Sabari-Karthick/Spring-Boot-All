package com.batman.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.batman.model.User;

public interface IUserRepository extends JpaRepository<User, Long>{

}
