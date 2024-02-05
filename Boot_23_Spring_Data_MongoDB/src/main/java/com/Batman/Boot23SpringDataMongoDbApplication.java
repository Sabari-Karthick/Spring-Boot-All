package com.Batman;

import java.util.ArrayList;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

//import com.Batman.dto.CustomerDTO;
import com.Batman.service.ICustomerMgmtService;

@SpringBootApplication
public class Boot23SpringDataMongoDbApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(Boot23SpringDataMongoDbApplication.class, args);
		ICustomerMgmtService bean = context.getBean(ICustomerMgmtService.class);
		
		//System.out.println(bean.registerString(new CustomerDTO(333, "Gayle", "RCB")));
		bean.getByTeam("rcb").forEach(System.out::println);
		ArrayList<Integer> list = new ArrayList<>();
		list.add(10);
		list.add(18);
		list.add(17);
	System.out.println(bean.updateCustomerByNo(list, "IND"));
		((ConfigurableApplicationContext) context).close();
	}

}
