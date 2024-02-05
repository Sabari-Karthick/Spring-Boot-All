package com.batman.dto;

import java.io.Serializable;

public class StudentDTO implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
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

	public Integer getSno() {
		return sno;
	}

	public void setSno(Integer sno) {
		this.sno = sno;
	}

	public StudentDTO() {
		

	}

	public StudentDTO(String name, Double avg, String grade) {
	
		this.name = name;
		this.avg = avg;
		this.grade = grade;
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



	@Override
	public String toString() {
		return "StudentDTO [sno=" + sno + ", name=" + name + ", avg=" + avg + ", grade=" + grade + "]";
	}
}
