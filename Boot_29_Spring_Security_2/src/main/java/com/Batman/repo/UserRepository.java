package com.Batman.repo;

import org.springframework.data.repository.CrudRepository;

import com.Batman.model.User;

public interface UserRepository extends CrudRepository<User, Integer> {
	User findByusername(String username);

}
