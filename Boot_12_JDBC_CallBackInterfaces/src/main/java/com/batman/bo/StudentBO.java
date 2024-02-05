package com.batman.bo;

public class StudentBO {
	private Integer sno;
	private String name;
	private Double avg;
	private String grade;
	public String getGrade() {
		return grade;
	}

	public void setGrade(String grade) {
		this.grade = grade;
	}

	private String remark;

	public Integer getSno() {
		return sno;
	}

	public void setSno(Integer sno) {
		this.sno = sno;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Double getAvg() {
		return avg;
	}

	public void setAvg(Double avg) {
		this.avg = avg;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	@Override
	public String toString() {
		return "StudentBO [sno=" + sno + ", name=" + name + ", avg=" + avg + ", grade=" + grade + ", remark=" + remark
				+ "]";
	}
}
