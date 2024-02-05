package com.Batman.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.Batman.dao.EmployeeDAO;

@Component
public class EmployeeRunner implements CommandLineRunner{//SBA.run() trigger if any runner implementation available
	@Autowired
	private EmployeeDAO dao;

	@Override
	public void run(String... args) throws Exception {
		dao.saveEmployee();
		System.out.println();
		dao.deleteEmployee();
	}

}
