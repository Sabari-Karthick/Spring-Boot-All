package com.batman.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.batman.Dao.IEmployeeDao;
@Service
public class EmployeeServiceImpl implements IEmployeeService {
    @Autowired
	private IEmployeeDao dao;
	@Override
	public List<Map<String, Object>> getEmployeeDetailsByDesignation(String des1, String des2) {
		return dao.getEmployeeDetailsByDesignation(des1, des2);
	}

	@Override
	public int getEmployeeCount() {
		return dao.getEmployeeCount();
	}

	@Override
	public Map<String, Object> getEmployeeByID(int id) {
		return dao.getEmployeeByID(id);
	}

	@Override
	public int insertEmployee(String name, double salary, String designation) {
		return dao.insertEmployee(name, salary, designation);
	}

	@Override
	public int updateEmployeeDetails(double newSalary, String desg) {
		return dao.updateEmployeeDetails(newSalary, desg);
	}

}
