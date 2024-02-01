package com.batman.service;

import java.util.List;

import com.batman.dto.EmployeeDTO;

public interface IService {
	List<EmployeeDTO> getEmployeeByRole(String role);
}
