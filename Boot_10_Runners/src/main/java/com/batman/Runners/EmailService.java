package com.batman.Runners;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
@Component
public class EmailService implements ApplicationRunner {

	@Override
	public void run(ApplicationArguments args) throws Exception {
      System.out.println("Email Service Started!!");
      System.out.println(args);
	}

}
