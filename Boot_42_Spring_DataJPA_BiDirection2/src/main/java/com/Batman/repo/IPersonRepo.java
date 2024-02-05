package com.Batman.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.Batman.model.Person;

public interface IPersonRepo extends JpaRepository<Person,Integer>{

	
	@Query("select p.id,p.name,ph.contactID,ph.phoneNo from  Person p inner join  p.contacts ph")
	List<Object[]> fetchByJoin();
		
	
	
}
