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
	private IService iService;
	
	@Override
	public String save(EmployeeVO vo) {
		EmployeeDTO dto = new EmployeeDTO();
		dto.setEname(vo.getEname());
		dto.setEage(Integer.parseInt(vo.getEage()));
		dto.setEloc(vo.getEloc());
		
		return iService.save(dto);
	}

	@Override
	public List<EmployeeVO> findAllEmployees() {
		List<EmployeeDTO> employees = iService.findAllEmployees();
		List<EmployeeVO> employeeVOs = new ArrayList<EmployeeVO>();
		EmployeeVO employeeVO = null;
		for (EmployeeDTO dto: employees) {
			employeeVO = new EmployeeVO();
			employeeVO.setEid(dto.getEid().toString());
			employeeVO.setEname(dto.getEname());
			employeeVO.setEage(dto.getEage().toString());
			employeeVO.setEloc(dto.getEloc());
			employeeVOs.add(employeeVO);
		}
		return employeeVOs;
	}

	@Override
	public EmployeeVO findById(Integer eid) {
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
