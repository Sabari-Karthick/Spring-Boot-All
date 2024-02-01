package com.batman;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.batman.comp.BillGenerator;
import com.zack.beans.DebitCardPayment;
import com.zack.beans.Payment;

@SpringBootApplication
public class Boot8UsageOfSpelApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(Boot8UsageOfSpelApplication.class, args);
		BillGenerator bean = context.getBean(BillGenerator.class);
		System.out.println(bean);
		
		Payment payment = new Payment(new DebitCardPayment());
		boolean doPayment = payment.doPayment(bean.getBillAmount());
		if(doPayment) {
			System.out.println("Payed");
		}
		
		((ConfigurableApplicationContext) context).close();
	}

}
