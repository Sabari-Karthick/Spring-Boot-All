package com.batman;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.batman.dto.StudentDTO;
import com.batman.service.IStudentService;


@SuppressWarnings("unused")
@SpringBootApplication
public class Boot_12_JDBC_CallBackInterfacesApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(Boot_12_JDBC_CallBackInterfacesApplication.class, args);
		try {
			IStudentService bean = context.getBean(IStudentService.class);
		//	StudentDTO dto = new StudentDTO("Thor",73.7,"C+");
			
	//	System.out.println("No Of rows Inserted::"+bean.insertStudentRecord(dto));
			
			System.out.println(bean.getStudentById(2));
			bean.getAllStudents().forEach(System.out::println);
			System.out.println("********************************************************************");
			bean.getStudentByRemark("Good", "Bad").forEach(System.out::println);
			
		} catch (Exception e) {
			System.out.println("Exception::" + e.getMessage());
		}
		((ConfigurableApplicationContext) context).close();
	}

}
