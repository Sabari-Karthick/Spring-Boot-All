package com.batman.comp;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class WishMessageGenerator {
     @Autowired 
	 private LocalDateTime date;
     
     public String greet(String name) {
		int hour = date.getHour();
		if(hour<12) {
			return "Hi "+name+" "+date;
		}
		else {
			
			return "Bye "+name+" "+date;
		}
	}
     
}
