package com.Batman.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Batman.model.Person;
import com.Batman.model.PhoneNumber;
import com.Batman.repo.IPNrepo;
import com.Batman.repo.IPersonRepo;

@Service
public class ServiceClass {
	
	@Autowired
	private IPersonRepo personRepo;
	@Autowired
	private IPNrepo nrepo;
	
	
	public void savePerson(Person person) {
		Integer id = personRepo.save(person).getId();
		System.out.println("Saved with ID:: "+id);
	}
	
	public void SavePN(Iterable<PhoneNumber> numbers  ) {
		for (PhoneNumber phoneNumber : numbers) {
			nrepo.save(phoneNumber);
			
		}
	}
	
	

}
