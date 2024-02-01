package com.batman;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.batman.comp.Company;
import com.batman.comp.Company2;

@SpringBootApplication
public class Boot4DependencyInjectionApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(Boot4DependencyInjectionApplication.class, args);
		
		Company2 bean1 = context.getBean(Company2.class);
		System.out.println(bean1);
		Company bean = context.getBean(Company.class);
		System.out.println(bean);
		((ConfigurableApplicationContext) context).close();
	}

}
