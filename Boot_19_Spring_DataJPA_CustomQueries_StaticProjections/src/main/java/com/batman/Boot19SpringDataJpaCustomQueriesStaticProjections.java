package com.batman;

import java.util.ArrayList;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.batman.service.ICoronaVaccineMgmtService;
import com.batman.type.ResultView2;

@SpringBootApplication
public class Boot19SpringDataJpaCustomQueriesStaticProjections {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(Boot19SpringDataJpaCustomQueriesStaticProjections.class,
				args);
		ICoronaVaccineMgmtService bean = context.getBean(ICoronaVaccineMgmtService.class);
		ArrayList<String> vaccineNames = new ArrayList<>();
		vaccineNames.add("covaxine");
		vaccineNames.add("Bane's Venom");
		bean.searchInNames(vaccineNames).forEach(vaccine -> System.out
				.println(vaccine.getCompany() + "----" + vaccine.getDoseCount() + "------" + vaccine.getPrice()));
		
		System.out.println("************************************************************");
		bean.searchByCompany("Dai",ResultView2.class).forEach(vaccine->System.out.println(vaccine.getCompany()+"------->"+vaccine.getPrice()));
		System.out.println("************************************************************");
		bean.findVaccineWithinPrice(100.0, 200.0).forEach(System.out::println);
		((ConfigurableApplicationContext) context).close();
	}

}
