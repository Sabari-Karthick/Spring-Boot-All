package com.batman.Dao;

import java.util.List;

import com.batman.bo.StudentBO;

public interface IStudentDao {
	int insertStudentRecord(StudentBO bo);
	StudentBO getStudentById(int id);
	List<StudentBO> getAllStudents();
	List<StudentBO> getStudentByRemark(String rm1,String rm2);

}
