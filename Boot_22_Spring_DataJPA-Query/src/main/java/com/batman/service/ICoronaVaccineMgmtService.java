package com.batman.service;

import java.util.Date;
import java.util.List;

import com.batman.bo.CoronnaVaccine;


public interface ICoronaVaccineMgmtService {
	List<CoronnaVaccine> searchByCompany(String vendor);
	List<CoronnaVaccine> searchWithinPrice(Double price1,Double price2);
	int updatePriceByCompany(String company,Double value);
	List<Date> getSystemDate();
}
