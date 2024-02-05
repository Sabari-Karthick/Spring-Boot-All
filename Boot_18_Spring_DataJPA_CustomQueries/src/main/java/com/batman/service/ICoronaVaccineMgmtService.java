package com.batman.service;

import java.util.Collection;
import java.util.List;

import com.batman.bo.CoronnaVaccine;

public interface ICoronaVaccineMgmtService {
	List<CoronnaVaccine> fetchDetailsWithinDoseCount(Integer doseCount);
	List<CoronnaVaccine> fetchDetailsBetweenPriceRange(Double price1,Double price2);
	List<CoronnaVaccine> fetchDetailsByCountryandDoseRange(Collection<String> countries,Integer startDose,Integer endDose);
	
}
