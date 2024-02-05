package com.batman.service;


import java.util.Date;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.batman.Dao.ICoronaVaccineMgmtRepo;
import com.batman.bo.CoronnaVaccine;



@Service(value = "service")
@Transactional
public class CoronaMgmtServiceImpl implements ICoronaVaccineMgmtService {
    @Autowired
	private ICoronaVaccineMgmtRepo repo;

	@Override
	public List<CoronnaVaccine> searchByCompany(String vendor) {
		return repo.searchByCompany(vendor);
	}

	@Override
	public List<CoronnaVaccine> searchWithinPrice(Double price1, Double price2) {
		return repo.searchWithinPrice(price1, price2);
	}

	@Override
	public int updatePriceByCompany(String company,Double value) {
		return repo.updatePriceByCompany(company,value);
	}

	@Override
	public List<Date> getSystemDate() {
		return repo.getSystemDate();
	}

	
    
}