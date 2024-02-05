package com.Batman.dao;

import org.springframework.data.repository.CrudRepository;

import com.Batman.model.User;

public interface IUserDetailsRepository extends CrudRepository<User, Integer> {

}
