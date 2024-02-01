package com.batman;

import java.time.LocalDateTime;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;

import com.batman.comp.WishMessageGenerator;

@SpringBootApplication
public class Boot1DependencyInjectionApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(Boot1DependencyInjectionApplication.class, args);
		WishMessageGenerator bean = context.getBean(WishMessageGenerator.class);
		System.out.println(bean.greet("Batman"));
		((ConfigurableApplicationContext)context).close();
	}
	@Bean
	public LocalDateTime getDate() {
		return LocalDateTime.now();
	}

}
