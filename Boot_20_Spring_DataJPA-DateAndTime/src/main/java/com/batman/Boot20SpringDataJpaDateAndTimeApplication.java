package com.batman;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.batman.bo.Appoinment;
import com.batman.service.IAppointMgmtService;

@SpringBootApplication
public class Boot20SpringDataJpaDateAndTimeApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(Boot20SpringDataJpaDateAndTimeApplication.class, args);
		IAppointMgmtService bean = context.getBean(IAppointMgmtService.class);
     Appoinment appoinment = new Appoinment(LocalDateTime.of(2023, 6, 20, 12, 30), LocalDate.of(2023, 6, 19), LocalTime.of(7, 29, 59));
     String bookAppointment = bean.bookAppointment(appoinment);
     System.out.println("Booked Status::"+bookAppointment);
     bean.getAllApointments().forEach(System.out::println);
		
		((ConfigurableApplicationContext) context).close();
	}

}
