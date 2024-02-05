package com.batman.Dao;


import java.util.Collection;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.batman.bo.CoronnaVaccine;
import java.lang.Integer;

public interface ICoronaVaccineMgmtRepo extends JpaRepository<CoronnaVaccine, Long>{
   List<CoronnaVaccine> findByDoseCountLessThanEqual (Integer dosecount);
   List<CoronnaVaccine> findByPriceGreaterThanAndPriceLessThanEqual(Double price1,Double price2);
   List<CoronnaVaccine> findByCountryInAndDoseCountBetween(Collection<String> countries,Integer startCount , Integer endCount);
}
