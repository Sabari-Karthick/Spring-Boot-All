package com.batman;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.batman.bo.CoronnaVaccine;
import com.batman.service.ICoronaVaccineMgmtService;

@SpringBootApplication
public class Boot15SpringDataJpaApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(Boot15SpringDataJpaApplication.class, args);
		ICoronaVaccineMgmtService bean = context.getBean(ICoronaVaccineMgmtService.class);
		/*
		 * CoronnaVaccine vaccine = new CoronnaVaccine();
		 * vaccine.setName("Bane's Venom"); vaccine.setCompany("Wayne Enterprise");
		 * vaccine.setCountry("Gotham"); vaccine.setDoseCount(1);
		 * vaccine.setPrice(93450.43);
		 * System.out.println(bean.registerVaccine(vaccine));
		 */
		/*
		 * ArrayList<CoronnaVaccine> vaccines = new ArrayList<>(); CoronnaVaccine
		 * vaccine1 = new
		 * CoronnaVaccine("Las Of Pit","Ras al Gul","The League of Assasins",12903.45,
		 * 120); CoronnaVaccine vaccine2 = new
		 * CoronnaVaccine("Dai's Venom","Dai","Ruban Lav",100.45,3); CoronnaVaccine
		 * vaccine3 = new CoronnaVaccine("","Dai","Ruban Lav",100.45,3);
		 * vaccines.add(vaccine1); vaccines.add(vaccine2); vaccines.add(vaccine3);
		 * Iterable<CoronnaVaccine> batch = bean.registerInBatch(vaccines);
		 * batch.forEach(System.out::println);
		 */
//	System.out.println(	bean.deleteById(5L));
		
//		bean.getAllRecords().forEach(System.out::println);
		System.out.println(bean.getVaccineByID(2L).orElseThrow(()->new IllegalArgumentException("No records Found....")));
		Optional<CoronnaVaccine> optional = bean.getVaccineByID(3L);
	
		if(optional.isPresent()) {
			System.out.println(optional.get());
		}
		optional.orElseThrow(()-> new IllegalArgumentException("No records Found...."));
		
		List<Long> recordIDs = new ArrayList<>();
		recordIDs.add(5L);
		recordIDs.add(7L);
		recordIDs.add(8L);
		System.out.println(bean.deleteInBatch(recordIDs));
		
		((ConfigurableApplicationContext) context).close();
	}

}
