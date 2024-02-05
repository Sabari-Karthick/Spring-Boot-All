package com.batman;



import java.util.ArrayList;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.batman.bo.CoronnaVaccine;
import com.batman.service.ICoronaVaccineMgmtService;

@SpringBootApplication
public class Boot17SpringDataJpaJpaRepository {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(Boot17SpringDataJpaJpaRepository.class, args);
		ICoronaVaccineMgmtService bean = context.getBean(ICoronaVaccineMgmtService.class);
		CoronnaVaccine coronnaVaccine = new CoronnaVaccine();//if only empty object is provided it get all the records
		coronnaVaccine.setDoseCount(2);//if some values are assigned and searched it get all the records  with that matching values
        bean.searchAllVaccinesByGivenData(coronnaVaccine, true, "price").forEach(System.out::println);;
        ArrayList<Long> list = new ArrayList<>();
        list.add(5L);
        list.add(6L);
        System.out.println(bean.deleteByBatch(list));
        
        ((ConfigurableApplicationContext) context).close();
	}

}
