package com.batman.runner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.batman.entity.XEmployee;
import com.batman.repo.IEmployeeRepo;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class TestRunner implements CommandLineRunner {

	private final IEmployeeRepo employeeRepo;

	@Override
	public void run(String... args) throws Exception {
		log.info("Entering Runner ..");
		XEmployee xEmployee = new XEmployee();
		xEmployee.setEmployeeName("Zack");
		xEmployee.setAge(21);
		xEmployee.setActive(true);
		XEmployee employee = employeeRepo.save(xEmployee);
		XEmployee xEmployee1 = new XEmployee();
		xEmployee.setEmployeeName("Zack2");
		xEmployee.setAge(21);
		xEmployee.setActive(true);
		XEmployee employee1 = employeeRepo.save(xEmployee1);
		log.info("Employee Saved with ID :: {}", employee.getEmployeeId());
		log.info("Employee Saved with ID :: {}", employee1.getEmployeeId());
		log.info("Leaving Runner ..");
	}

}
