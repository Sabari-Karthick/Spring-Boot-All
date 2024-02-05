package com.Batman.service;

import java.util.Arrays;

import javax.mail.internet.MimeMessage;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class InvoiceMailService implements IInvoiceMailService {

	@Autowired
	private JavaMailSender sender;
	
	@Value("${spring.mail.username}")
	private String fromEmail;
	
	@Override
	public String sendInvoice(String[] items, double[] prices, String[] toEmails) throws Exception {
		double amt = 0.0;
		for (double price : prices) {
		amt = amt + price;
		}
		String msg = Arrays.toString(items) + "with price :: " +Arrays.toString(prices)+ " are purchase with billamout :: " + amt;
	    String status = sendMail(msg, toEmails);
		
		return msg+"----->"+status;
	}
	
	private String sendMail(String msg, String[] toEmails) throws Exception {
		MimeMessage message = sender.createMimeMessage();
         MimeMessageHelper helper = new MimeMessageHelper(message,true);
         helper.setCc(toEmails);
         helper.setFrom(fromEmail);
         helper.setSubject("INVOICE DA BUNDA!!");
         helper.setText(msg);
         sender.send(message);
		
		return "Sent";
	}
	

}
