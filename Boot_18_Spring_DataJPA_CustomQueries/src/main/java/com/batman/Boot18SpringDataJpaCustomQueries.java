package com.batman;




import java.util.ArrayList;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.batman.service.ICoronaVaccineMgmtService;


@SpringBootApplication
public class Boot18SpringDataJpaCustomQueries {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(Boot18SpringDataJpaCustomQueries.class, args);
		ICoronaVaccineMgmtService bean = context.getBean(ICoronaVaccineMgmtService.class);
		bean.fetchDetailsWithinDoseCount(10).forEach(System.out::println);
		bean.fetchDetailsBetweenPriceRange(100.0, 200.0).forEach(System.out::println);
		ArrayList<String> arrayList = new ArrayList<>();
		arrayList.add("ind");
		arrayList.add("gotham");
        bean.fetchDetailsByCountryandDoseRange(arrayList, 1, 10).forEach(System.out::println);
        ((ConfigurableApplicationContext) context).close();
	}

}
