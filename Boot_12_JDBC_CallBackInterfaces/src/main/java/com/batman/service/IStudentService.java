package com.batman.service;

import java.util.List;

import com.batman.dto.StudentDTO;

public interface IStudentService {
	int insertStudentRecord(StudentDTO dto);
	StudentDTO getStudentById(int id);
	List<StudentDTO> getAllStudents();
	List<StudentDTO> getStudentByRemark(String rm1,String rm2);
}
