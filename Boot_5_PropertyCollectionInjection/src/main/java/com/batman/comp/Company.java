package com.batman.comp;

import java.util.List;

import org.springframework.stereotype.Component;

@Component
public class Company {
  
	private String name;
	private Integer empCount;
	private List<String> dept;
	@Override
	public String toString() {
		return "Company [name=" + name + ", empCount=" + empCount + ", dept=" + dept + "]";
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Integer getEmpCount() {
		return empCount;
	}
	public void setEmpCount(Integer empCount) {
		this.empCount = empCount;
	}
	public List<String> getDept() {
		return dept;
	}
	public void setDept(List<String> dept) {
		this.dept = dept;
	}

	
}
