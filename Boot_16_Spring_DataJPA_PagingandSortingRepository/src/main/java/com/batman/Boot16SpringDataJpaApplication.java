package com.batman;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.batman.service.ICoronaVaccineMgmtService;

@SpringBootApplication
public class Boot16SpringDataJpaApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(Boot16SpringDataJpaApplication.class, args);
		ICoronaVaccineMgmtService bean = context.getBean(ICoronaVaccineMgmtService.class);
//		bean.fetchDetails(false, "price","doseCount").forEach(System.out::println);
		
		/*
		 * for(int i=0;i<3;i++) { bean.fetchByPageNumber(i, 3, false,
		 * "price").forEach(System.out::println);
		 * System.out.println("*****************************************************");
		 * }
		 */
		
		
		bean.fetchByPageSize(2);
        ((ConfigurableApplicationContext) context).close();
	}

}
