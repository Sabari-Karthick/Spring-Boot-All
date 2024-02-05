package com.batman.dao;

import java.util.List;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.batman.dto.Student;
@Repository
public class StudentDaoImpl implements IStudentDao {
   @Autowired
   private SessionFactory factory;	
	
	@Override
	public int insertRecord(Student student) {
	      
		return (int) factory.openSession().save(student);//returns a session bound to a context - you don't need to close this.
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Student> getAllRecord() {
		return factory.openSession().createQuery("from com.batman.dto.Student").getResultList();
	}

}
