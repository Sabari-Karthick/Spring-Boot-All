package com.Batman.runner;

import java.util.Set;
import java.util.TreeSet;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
//import org.springframework.stereotype.Component;

import com.Batman.model.Person;
import com.Batman.model.PhoneNumber;
import com.Batman.service.ServiceClass;

//@Component
public class ChildSaveRunner implements CommandLineRunner {
	@Autowired
	private ServiceClass serviceClass;

	@Override
	public void run(String... args) throws Exception {
		  Person p1 = new Person("Bhuvi");
		  
		  PhoneNumber n1 = new PhoneNumber(88842137628L);
		  PhoneNumber n2 = new PhoneNumber(76070023623L);
		 
		  
		  Set<PhoneNumber> Contacts1 = new TreeSet<PhoneNumber>();
		  Contacts1.add(n1);
		  Contacts1.add(n2);
		  n1.setPerson(p1);
		  n2.setPerson(p1);
		  p1.setContacts(Contacts1);
		  serviceClass.SavePN(Contacts1);
		
	}

}
