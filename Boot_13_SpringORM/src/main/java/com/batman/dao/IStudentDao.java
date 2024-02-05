package com.batman.dao;

import java.util.List;

import com.batman.dto.Student;

public interface IStudentDao {
     int insertRecord(Student student);
     List<Student> getAllRecord();
}
