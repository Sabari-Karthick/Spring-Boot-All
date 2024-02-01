package com.batman;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.ImportResource;

import com.batman.bean_target.Student;

@SpringBootApplication
@ImportResource(locations = "com/batman/config/applicationContext.xml")
public class Boot7JavaConfigurationApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(Boot7JavaConfigurationApplication.class, args);
		Student bean = context.getBean(Student.class);
		bean.prepareExam("Java");
		((ConfigurableApplicationContext) context).close();
	}

}
