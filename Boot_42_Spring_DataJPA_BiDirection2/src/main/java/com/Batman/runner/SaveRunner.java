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
public class SaveRunner implements CommandLineRunner {
	@Autowired
	private ServiceClass serviceClass;

	@Override
	public void run(String... args) throws Exception {
		  Person p1 = new Person("Virat");
		  Person p2 = new Person("Dhoni");
		  
		  PhoneNumber n1 = new PhoneNumber(6261637628L);
		  PhoneNumber n2 = new PhoneNumber(9029323623L);
		  PhoneNumber n3 = new PhoneNumber(9023242323L);
		  PhoneNumber n4 = new PhoneNumber(8883242323L);
		 
		  
		  Set<PhoneNumber> Contacts1 = new TreeSet<PhoneNumber>();
		  Set<PhoneNumber> Contacts2 = new TreeSet<PhoneNumber>();
		  Contacts1.add(n1);
		  Contacts1.add(n2);
		  
		  Contacts2.add(n3);
		  Contacts2.add(n4);
		  p1.setContacts(Contacts1);
		  p2.setContacts(Contacts2);
		 n1.setPerson(p1);
		 n2.setPerson(p1);
		 n3.setPerson(p2);
		 n4.setPerson(p2);
		 serviceClass.savePerson(p1);
		   serviceClass.savePerson(p2); //Saved Parent which leads to saving child
		  
		  
		
	}

}
