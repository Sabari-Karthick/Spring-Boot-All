package com.batman;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.batman.dao.IStudentDao;
//import com.batman.dto.Student;

@SpringBootApplication
public class Boot13SpringOrmApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(Boot13SpringOrmApplication.class, args);
		IStudentDao bean = context.getBean(IStudentDao.class);
//		Student student = new Student();
//		student.setName("Zack");
//		student.setAvg(90.5);
//		student.setGrade("A");
//		bean.insertRecord(student);
		System.out.println(bean.getAllRecord());
		((ConfigurableApplicationContext) context).close();
	}

}
