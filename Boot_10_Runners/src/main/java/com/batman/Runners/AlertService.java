package com.batman.Runners;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
@Component
public class AlertService implements CommandLineRunner {

	@Override
	public void run(String... args) throws Exception {
           System.out.println("Alert Message Sent!!");
	}

}
