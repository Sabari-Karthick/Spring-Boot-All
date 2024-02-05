package com.Batman;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.core.annotation.Order;

import com.Batman.dao.ICustomerRepo;
import com.Batman.model.customer.Customer;
import com.Batman.model.product.Product;
import com.Batman.repo.IProductRepo;


@SpringBootApplication
@Order(value = 2)
public class Boot40SpringDataJpaMultipleDbApplication implements CommandLineRunner{

	@Autowired
	   private ICustomerRepo cr;
	   
		@Autowired
	   private IProductRepo pr;
	
	
	public static void main(String[] args) {
		SpringApplication.run(Boot40SpringDataJpaMultipleDbApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		cr.saveAll(Arrays.asList(

				new Customer(18, "Virat", "rcb.in"), new Customer(7, "Dhoni", "csk.in")

		)

		);
		pr.saveAll(Arrays.asList(
				new Product(2,"#12",100.00),
				new Product(3,"#13",99.00)
				
				));

		System.out.println(cr.findAll());
		System.out.println(pr.findAll());
	}

}
