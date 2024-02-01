package com.batman;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.zack.beans.DebitCardPayment;
import com.zack.beans.Payment;


@SpringBootTest
class Boot8UsageOfSpelApplicationTests {

	@Test
	void chechBillAmount() {
		Payment payment = new Payment(new DebitCardPayment());
		assertEquals(true, payment.doPayment(1200.0));
		
	}
	

}
