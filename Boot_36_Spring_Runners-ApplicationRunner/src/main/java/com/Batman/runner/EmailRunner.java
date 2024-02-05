package com.Batman.runner;

import java.util.Arrays;
import java.util.Set;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;


@Component
public class EmailRunner implements ApplicationRunner
{
	@Value("${spring.application.name}")
	private  String name;

	
	@Override
	public void run(ApplicationArguments args) throws Exception {
         System.out.println("Application Runner Args::"+ Arrays.asList(args.getSourceArgs()));
         System.out.println("Non Optional Args::"+args.getOptionNames());
         Set<String> names = args.getOptionNames();
         for (String string : names) {
			System.out.println(string+"::"+args.getOptionValues(string));
		}
         System.out.println("Overrided From the command Line::"+name);
         
	}

}
