package com.Batman;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.Batman.service.IInvoiceMailService;

@SpringBootApplication
public class Boot39SpringMailApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(Boot39SpringMailApplication.class, args);
		IInvoiceMailService bean = context.getBean(IInvoiceMailService.class);
		
		
		try {
			String invoice = bean.sendInvoice(new String[] {"Iphone 14 pro max","Samsung S23 Ultra"}, new double[] {14400.56,11200.99}, new String[] {"saba.20fcs21@gct.ac.in","sabariks2003@gmail.com"});
			System.out.println(invoice);
		} catch (Exception e) {
			e.printStackTrace();
		}
		((ConfigurableApplicationContext) context).close();
	}

}
