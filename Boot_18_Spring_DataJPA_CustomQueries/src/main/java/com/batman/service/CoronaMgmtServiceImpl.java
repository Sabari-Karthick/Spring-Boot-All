package com.batman.service;


import java.util.Collection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.batman.Dao.ICoronaVaccineMgmtRepo;
import com.batman.bo.CoronnaVaccine;



@Service(value = "service")
public class CoronaMgmtServiceImpl implements ICoronaVaccineMgmtService {
    @Autowired
	private ICoronaVaccineMgmtRepo repo;

	@Override
	public List<CoronnaVaccine> fetchDetailsWithinDoseCount(Integer doseCount) {
		return repo.findByDoseCountLessThanEqual(doseCount);
	}

	@Override
	public List<CoronnaVaccine> fetchDetailsBetweenPriceRange(Double price1, Double price2) {
		return repo.findByPriceGreaterThanAndPriceLessThanEqual(price1, price2);
	}

	@Override
	public List<CoronnaVaccine> fetchDetailsByCountryandDoseRange(Collection<String> countries, Integer startDose,
			Integer endDose) {
		return repo.findByCountryInAndDoseCountBetween(countries, startDose, endDose);
	}

	

}
