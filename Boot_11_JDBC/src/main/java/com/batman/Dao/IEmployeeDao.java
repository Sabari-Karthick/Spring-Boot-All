package com.batman.Dao;

import java.util.List;
import java.util.Map;

public interface IEmployeeDao {
	List<Map<String,Object>> getEmployeeDetailsByDesignation(String des1,String des2);
	int getEmployeeCount();
	Map<String, Object> getEmployeeByID(int id);
	int insertEmployee(String name,double salary,String designation);
	int updateEmployeeDetails(double newSalary,String desg);
    	

}
