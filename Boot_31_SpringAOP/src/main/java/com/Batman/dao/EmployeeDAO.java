package com.Batman.dao;

import org.springframework.stereotype.Component;

@Component
public class EmployeeDAO {

	public void saveEmployee() {
		System.out.println("Employee Saved");
	}
	
	public void deleteEmployee() {
		System.out.println("Employee Deleted");
	}
	
	
}
