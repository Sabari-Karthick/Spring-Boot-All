package com.batman;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(exclude = {
		org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration.class })
public class Boot56SpringSecuirtyPasetoApplication {

	public static void main(String[] args) {
		SpringApplication.run(Boot56SpringSecuirtyPasetoApplication.class, args);
	}

}
