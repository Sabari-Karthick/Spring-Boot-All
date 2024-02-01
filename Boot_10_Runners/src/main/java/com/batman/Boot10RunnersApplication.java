package com.batman;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Boot10RunnersApplication {

	public static void main(String[] args) {
		System.out.println("Container Started");
		SpringApplication.run(Boot10RunnersApplication.class, args);
	}

}
