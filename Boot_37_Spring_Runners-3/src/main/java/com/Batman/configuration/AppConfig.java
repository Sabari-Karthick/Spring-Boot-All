package com.Batman.configuration;

//import java.util.Arrays;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.Batman.test.SampleTest;

@Configuration
public class AppConfig {
	
	
	@Bean
	public CommandLineRunner getRunner() {
//	return 	new CommandLineRunner() {
//			
//			@Override
//			public void run(String... args) throws Exception {
//				System.out.println("CommandLinerRunner::"+Arrays.asList(args));
//			}
//		};
		//return  (args)-> System.out.println("CommandLinerRunner::"+Arrays.asList(args));
		
		return SampleTest::test;
	}

}
