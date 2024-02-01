package com.batman;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.batman.service.IEmployeeService;

@SpringBootApplication
public class Boot11JdbcApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(Boot11JdbcApplication.class, args);
		IEmployeeService bean = context.getBean(IEmployeeService.class);
		try {
			System.out.println(bean.getEmployeeCount());
			System.out.println(bean.getEmployeeDetailsByDesignation("king", "mad titan"));
			System.out.println(bean.getEmployeeByID(4));
//			System.out.println("No of rows Inserted::" + bean.insertEmployee("Hulk", 120023.25, "Beast"));
//			System.out.println("No of rows Updated::" + bean.updateEmployeeDetails(2500000.99, "King"));
		} catch (Exception e) {
			System.out.println("Exception::" + e.getMessage());
		}
		((ConfigurableApplicationContext) context).close();
	}

	

}
