package com.batman;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.ImportResource;

import com.batman.bean_target.Student;

@SpringBootApplication
@ImportResource(locations = "com/batman/config/applicationContext.xml")
public class Boot14SpringLoggingLog4jApplication {

	public static void main(String[] args) {
		
		ApplicationContext context = SpringApplication.run(Boot14SpringLoggingLog4jApplication.class, args);
		Student student = context.getBean(Student.class);
		student.prepareExam("java");
		
		
		((ConfigurableApplicationContext) context).close();
	}

}
