package com.batman.dto;


public class EmployeeDTO {
	private String name;
	private String role;
	private String loc;
	private Integer salary;
	private Integer deptNo;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public String getLoc() {
		return loc;
	}
	public void setLoc(String loc) {
		this.loc = loc;
	}
	public Integer getSalary() {
		return salary;
	}
	public void setSalary(Integer salary) {
		this.salary = salary;
	}
	public Integer getDeptNo() {
		return deptNo;
	}
	public void setDeptNo(Integer deptNo) {
		this.deptNo = deptNo;
	}
	@Override
	public String toString() {
		return "EmployeeDTO [name=" + name + ", role=" + role + ", loc=" + loc + ", salary=" + salary + ", deptNo="
				+ deptNo + "]";
	}

}
