package com.Batman.aspects;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class TransactionManagementClass {
	
//	@Pointcut("execution(public * com.Batman.dao.*.*(..))")
	@Pointcut("@annotation(com.Batman.annotation.MyTx)")
	public void p1() {
		
	}
	
	@Before("p1()")
	public void beforeTransaction() {
		System.out.println("TransactionManagementClass.beforeTransaction()");
	}
	
	@After("p1()")
	public void afterTransaction() {
		System.out.println("TransactionManagementClass.afterTransaction()");
	}

}
