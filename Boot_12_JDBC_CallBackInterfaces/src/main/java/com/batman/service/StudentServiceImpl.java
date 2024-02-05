package com.batman.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.batman.Dao.IStudentDao;
import com.batman.bo.StudentBO;
import com.batman.dto.StudentDTO;
@Service
public class StudentServiceImpl implements IStudentService {
    @Autowired
	private IStudentDao dao;
	@Override
	public int insertStudentRecord(StudentDTO dto) {
		StudentBO bo = new StudentBO();
		BeanUtils.copyProperties(dto, bo);
		if(dto.getGrade().equals("A")) {
			bo.setRemark("Excellent");
		}else {
			bo.setRemark("Good");
		}
		return dao.insertStudentRecord(bo) ;
	}
	@Override
	public StudentDTO getStudentById(int id) {
		StudentDTO dto = new  StudentDTO();
		BeanUtils.copyProperties(dao.getStudentById(id), dto);
		return dto;
	}
	@Override
	public List<StudentDTO> getAllStudents() {
		List<StudentDTO> dtos = new ArrayList<StudentDTO>();
		List<StudentBO> bos = dao.getAllStudents();
		for(StudentBO bo : bos) {
			StudentDTO dto = new StudentDTO();
			BeanUtils.copyProperties(bo,dto);
			dtos.add(dto);
		}
		return dtos;
	}
	@Override
	public List<StudentDTO> getStudentByRemark(String rm1, String rm2) {
		List<StudentDTO> dtos = new ArrayList<StudentDTO>();
		List<StudentBO> bos = dao.getStudentByRemark(rm1, rm2);
		for(StudentBO bo : bos) {
			StudentDTO dto = new StudentDTO();
			BeanUtils.copyProperties(bo,dto);
			dtos.add(dto);
		}
		return dtos;
	}

}
