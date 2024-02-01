package com.batman;

import java.util.List;
import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.batman.controller.IController;
import com.batman.vo.EmployeeVO;

@SpringBootApplication
public class Boot9ProfilesApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(Boot9ProfilesApplication.class, args);
		IController bean = context.getBean(IController.class);
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the role to search: ");
		String role = sc.nextLine();
		try {
		List<EmployeeVO> list = bean.getEmployeeByRole(role);
		if(list.isEmpty()) {
			System.out.println("No records!!");
		}
		
		list.forEach(System.out::println);
		}
		catch (Exception e) {
			System.out.println("No records!!");
			e.getMessage();
		}
		finally {
		  sc.close();	
			((ConfigurableApplicationContext) context).close();
		}
	}

}
