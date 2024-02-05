package com.Batman.aspects;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;

@Aspect
public class TransactionManagementClass {
	
	
	@Before("")
	public void beginTransaction() {
		System.out.println("Begin");
	}
	
	@After("")
	public void commitTransaction() {
		System.out.println("Committed");
	}

}
