package com.batman.repository;

import java.util.List;

import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

import com.batman.model.User;

public interface UserRepository extends ElasticsearchRepository<User,String>{
	List<User> findAll();
}
