package com.batman;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.batman.bo.CoronnaVaccine;
import com.batman.service.ICoronaVaccineMgmtService;

@SpringBootApplication
public class Boot22SpringDataJpaQueryApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(Boot22SpringDataJpaQueryApplication.class, args);
		ICoronaVaccineMgmtService bean = context.getBean(ICoronaVaccineMgmtService.class);
		List<CoronnaVaccine> vaccine = bean.searchByCompany("Dai");
		vaccine.forEach(System.out::println);
		bean.searchWithinPrice(100.0, 200.0).forEach(System.out::println);
		System.out.println("Records Updated:: "+bean.updatePriceByCompany("Dai",12.0));
		bean.getSystemDate().forEach(System.out::println);
		((ConfigurableApplicationContext) context).close();
	}

}
