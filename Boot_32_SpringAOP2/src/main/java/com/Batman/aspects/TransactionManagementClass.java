package com.Batman.aspects;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class TransactionManagementClass {
	@Pointcut("execution(public * com.Batman.dao.*.*())")
	public  void p1() {
		
	}
	
	
	@Before(value = "p1() ")
	public void beginTransaction() {
		System.out.println("Transaction Begin");
	}
	@After(value = "p1() ")
	public void afterTransaction() {
		System.out.println("Mail Sent");
	}
	@AfterThrowing(value = "p1() ",throwing = "obj")
	public void errorTransaction(Throwable obj) {
		System.out.println("Transaction RollBacked");
		System.out.println("Exeption:: "+obj.getMessage());
	}
	
	@AfterReturning(value="p1()",returning = "msg")
	public void commitTransaction(Object msg) {
		System.out.println(msg);
		System.out.println("Transaction Committed");
	}
	
	@Around(value = "p1()")
	public void around(ProceedingJoinPoint joinPoint) throws Throwable {
		System.out.println("I am the first point");
         Object object = joinPoint.proceed();
         System.out.println(object+"haha");
		System.out.println("I am the Second point");
	}

}
