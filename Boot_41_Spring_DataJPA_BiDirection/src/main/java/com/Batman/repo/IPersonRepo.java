package com.Batman.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Batman.model.Person;

public interface IPersonRepo extends JpaRepository<Person,Integer>{

}
