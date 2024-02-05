package com.Batman.service;

public interface IInvoiceMailService {
	public String sendInvoice(String[] items,double [] prices,String[] toEmails)
			throws Exception;
}
