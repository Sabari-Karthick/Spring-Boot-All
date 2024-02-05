package com.Batman.runners;

import java.util.Arrays;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;


@Component
public class A_TypeRunner implements CommandLineRunner{

	@Override
	public void run(String... args) throws Exception {
		System.out.println("A_TypeRunner.run()");
     System.out.println(Arrays.toString(args));		
	}

}
