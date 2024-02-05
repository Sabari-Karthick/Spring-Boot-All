package com.Batman.dao;


import org.springframework.stereotype.Component;

@Component
public class EmployeeDAO {

	public String saveEmployee() {
		//System.out.println("Employee Saved");
	//	throw new RuntimeException("Excetion Da Bunda Mavane");
		return "Employee Saved with ID :: 7";
	}
	
	public String  deleteEmployee() {
		return "Deleted 7";
	}

}
