package com.Batman.service;


import java.util.Optional;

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
	
	public void fetchByPerson() {
		personRepo.findAll().forEach(System.out::println);
	}
	

	public void fetchByPhone() {
		
		nrepo.findAll().forEach(n->System.out.println(n+"--> "+n.getPerson()));
	}
	
	
	public void deleteByPId(Integer id)
	{
		Optional<Person> optional = personRepo.findById(id);
		if(optional.isPresent()) {
			personRepo.delete(optional.get());
			System.out.println("Deleted");
		}
	}

	public void deleteByPnId(long l) {
		 PhoneNumber number = nrepo.findById(l).orElse(null);
		 System.out.println(number);
		number.setPerson(null);
		nrepo.delete(number);
		
	}
	
	
	public void fetch() {
		personRepo.fetchByJoin().forEach(row->{
			
			for (Object obj : row) {
				System.out.print(obj+" ");
				}
				System.out.println();
			
		});
	}
	
	

}
