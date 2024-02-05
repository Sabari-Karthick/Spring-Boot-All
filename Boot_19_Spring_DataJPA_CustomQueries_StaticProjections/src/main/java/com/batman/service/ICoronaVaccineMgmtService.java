package com.batman.service;

import java.util.Collection;
import java.util.List;

import com.batman.bo.CoronnaVaccine;
import com.batman.type.ReturnView;
import com.batman.type.View;

public interface ICoronaVaccineMgmtService {
	List<ReturnView> searchInNames(Collection<String> vaccineNames);
	<T extends View> List<T> searchByCompany(String company,Class<T> clazz);
	List<CoronnaVaccine> findVaccineWithinPrice(Double price1,Double price2);
	
}
