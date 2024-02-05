package com.Batman.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
//import org.springframework.stereotype.Component;

import com.Batman.service.ServiceClass;

//@Component
public class RetrieveRunner implements CommandLineRunner{

	@Autowired
	private ServiceClass serviceClass;
	
	@Override
	public void run(String... args) throws Exception {
		serviceClass.fetchByPerson();
		serviceClass.fetchByPhone();
	}

}
