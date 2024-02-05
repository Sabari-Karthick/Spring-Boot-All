package com.batman.service;

import java.util.List;

import com.batman.bo.CoronnaVaccine;

public interface ICoronaVaccineMgmtService {
   List<CoronnaVaccine> searchAllVaccinesByGivenData(CoronnaVaccine vaccine,boolean ascOrder,String... properties);
   CoronnaVaccine getVaccineById(Long id);
   String deleteByBatch(Iterable<Long> ids);
}
