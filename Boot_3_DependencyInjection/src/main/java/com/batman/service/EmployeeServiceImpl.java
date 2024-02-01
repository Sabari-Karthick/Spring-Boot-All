package com.batman.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.batman.bo.EmployeeBO;
import com.batman.dao.IDAO;
import com.batman.dto.EmployeeDTO;
@Service(value = "service")
public class EmployeeServiceImpl implements IService {
    @Autowired
	private IDAO idao;
	
	@Override
	public String save(EmployeeDTO employee) {
		EmployeeBO bo = new EmployeeBO();
		bo.setEname(employee.getEname());
		bo.setEage(employee.getEage());
		bo.setEloc(employee.getEloc());
		
		return idao.save(bo);
	}

	@Override
	public List<EmployeeDTO> findAllEmployees() {
		List<EmployeeBO> employees = idao.findAllEmployees();
		List<EmployeeDTO> dtos = new ArrayList<EmployeeDTO>();
		EmployeeDTO dto = null;
		for(EmployeeBO bo : employees) {
			dto= new  EmployeeDTO();
			
			dto.setEid(bo.getEid());
			dto.setEname(bo.getEname());
			dto.setEage(bo.getEage());
			dto.setEloc(bo.getEloc());
			dtos.add(dto);
		}
		return dtos;
	}

	@Override
	public EmployeeDTO findById(Integer eid) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String updateById(Integer eid) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String deleteById(Integer eid) {
		// TODO Auto-generated method stub
		return null;
	}

}
