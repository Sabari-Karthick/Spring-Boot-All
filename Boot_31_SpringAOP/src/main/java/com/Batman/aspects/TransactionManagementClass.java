package com.Batman.aspects;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component//if object is not created weaving won't happen
public class TransactionManagementClass {
	//Syntax:: AS RT pkname.Cname.mName(param)
//	@Pointcut("execution(public void com.Batman.dao.EmployeeDAO.saveEmployee())")
	@Pointcut("execution(public * com.Batman.dao.*.saveEmployee())")
	public  void p1() {
		
	}
	@Pointcut("execution(public * com.Batman.dao.*.deleteEmployee())")
	public  void p2() {
		
	}
	
	@Before(value = "p1() || p2()")//joinpoint
	public void beginTransaction() {
		System.out.println("Transaction Begin");
	}
	
	@After("p1() || p2()")
	public void commitTransaction() {
		System.out.println("Transaction Committed");
	}

}
