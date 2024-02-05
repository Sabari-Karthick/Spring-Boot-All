package com.batman.bo;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;


@Entity
public class CoronnaVaccine implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long regNo;
	private String name;
	private String company;
	private String country;
	private Double price;
	private Integer doseCount;
	public CoronnaVaccine() {
		
	}
	
	public CoronnaVaccine(String name, String company, String country, Double price, Integer doseCount) {
		this.name = name;
		this.company = company;
		this.country = country;
		this.price = price;
		this.doseCount = doseCount;
	}
	public Long getRegNo() {
		return regNo;
	}
	public void setRegNo(Long regNo) {
		this.regNo = regNo;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCompany() {
		return company;
	}
	public void setCompany(String company) {
		this.company = company;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public Double getPrice() {
		return price;
	}
	public void setPrice(Double price) {
		this.price = price;
	}
	public Integer getDoseCount() {
		return doseCount;
	}
	public void setDoseCount(Integer doseCount) {
		this.doseCount = doseCount;
	}
	@Override
	public String toString() {
		return "CoronnaVaccine [regNo=" + regNo + ", name=" + name + ", company=" + company + ", country=" + country
				+ ", price=" + price + ", doseCount=" + doseCount + "]";
	}

}
