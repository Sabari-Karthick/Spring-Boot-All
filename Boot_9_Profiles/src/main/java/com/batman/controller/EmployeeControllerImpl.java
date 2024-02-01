package com.batman.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.batman.dto.EmployeeDTO;
import com.batman.service.IService;
import com.batman.vo.EmployeeVO;
@Component(value = "controller")
public class EmployeeControllerImpl implements IController {
	@Autowired
	IService service;

	@Override
	public List<EmployeeVO> getEmployeeByRole(String role) {
	 List<EmployeeDTO> employeeByRole = service.getEmployeeByRole(role);
	 List<EmployeeVO> vos = new ArrayList<EmployeeVO>();
	 EmployeeVO  vo = null;
	 for (EmployeeDTO employeeDTO : employeeByRole) {
		 vo = new EmployeeVO();
		vo.setName(employeeDTO.getName());
		vo.setRole(employeeDTO.getRole());
		vo.setLoc(employeeDTO.getLoc());
		vo.setSalary(employeeDTO.getSalary().toString());
		vo.setDeptNo(employeeDTO.getDeptNo().toString());
		vos.add(vo);
	}
	 return vos;
	 
	 
	 
	 
	}
 
}
