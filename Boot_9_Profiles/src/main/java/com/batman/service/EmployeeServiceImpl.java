package com.batman.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.batman.bo.EmployeeBO;
import com.batman.dao.IDAO;
import com.batman.dto.EmployeeDTO;

@Service(value = "service")
public class EmployeeServiceImpl implements IService {
    @Autowired
	IDAO idao;
	@Override
	public List<EmployeeDTO> getEmployeeByRole(String role) {
		 List<EmployeeBO> employeeByRole = idao.getEmployeeByRole(role);
		
		 List<EmployeeDTO> dtos = new ArrayList<EmployeeDTO>();
		 EmployeeDTO dto = null;
		 for (EmployeeBO employeeBO : employeeByRole) {
				dto = new EmployeeDTO();
				BeanUtils.copyProperties(employeeBO, dto);//To use this all property name and type must be same
				/*
				 * dto.setName(employeeBO.getName()); dto.setRole(employeeBO.getRole());
				 * dto.setLoc(employeeBO.getLoc()); dto.setSalary(employeeBO.getSalary());
				 * dto.setDeptNo(employeeBO.getDeptNo());
				 */
				dtos.add(dto);
			}
		 return dtos;
	}


}
