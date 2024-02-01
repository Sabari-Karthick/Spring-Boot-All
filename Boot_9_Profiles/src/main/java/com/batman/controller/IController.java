package com.batman.controller;

import java.util.List;

import com.batman.vo.EmployeeVO;

public interface IController {
	List<EmployeeVO> getEmployeeByRole(String role);
  
}
