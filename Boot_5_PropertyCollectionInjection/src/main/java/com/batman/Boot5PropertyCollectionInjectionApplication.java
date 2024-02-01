package com.batman;

import java.time.LocalDateTime;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;

import com.batman.comp.Employee;

@SpringBootApplication
public class Boot5PropertyCollectionInjectionApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(Boot5PropertyCollectionInjectionApplication.class, args);
		Employee bean = context.getBean(Employee.class);
		System.out.println(bean);
		((ConfigurableApplicationContext) context).close();
	}
  
	@Bean(name = "date")
	public  LocalDateTime getDate() {
		return LocalDateTime.now();
	}
}
