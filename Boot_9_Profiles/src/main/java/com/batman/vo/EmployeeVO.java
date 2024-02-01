package com.batman.vo;

public class EmployeeVO {

	private String name;
	private String role;
	private String loc;
	private String salary;
	private String deptNo;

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

	public String getSalary() {
		return salary;
	}

	public void setSalary(String salary) {
		this.salary = salary;
	}

	public String getDeptNo() {
		return deptNo;
	}

	public void setDeptNo(String deptNo) {
		this.deptNo = deptNo;
	}

	@Override
	public String toString() {
		return "EmployeeVO [name=" + name + ", role=" + role + ", loc=" + loc + ", salary=" + salary + ", deptNo="
				+ deptNo + "]";
	}

}
