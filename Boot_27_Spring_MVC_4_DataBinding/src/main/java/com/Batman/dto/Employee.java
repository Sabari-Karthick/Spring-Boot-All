package com.Batman.dto;

import lombok.Data;

@Data
public class Employee {
	private int eno;
	private String ename;
	private String eadd;
	private float salary;

	public Employee() {
	}
}