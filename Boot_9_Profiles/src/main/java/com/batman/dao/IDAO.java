package com.batman.dao;

import java.util.List;

import com.batman.bo.EmployeeBO;

public interface IDAO {
	List<EmployeeBO> getEmployeeByRole(String role);
}
