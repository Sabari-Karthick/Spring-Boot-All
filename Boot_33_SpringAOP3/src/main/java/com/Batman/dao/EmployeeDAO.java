package com.Batman.dao;


import org.springframework.stereotype.Component;

import com.Batman.annotation.MyTx;

@Component
public class EmployeeDAO {
 
	@MyTx
	public String saveEmployee() {
		//System.out.println("Employee Saved");
	//	throw new RuntimeException("Excetion Da Bunda Mavane");
		return "Employee Saved with ID :: 7";
	}
	@MyTx
	public String  deleteEmployee() {
		return "Deleted 7";
	}

}
