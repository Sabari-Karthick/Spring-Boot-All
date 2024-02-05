package com.batman.service;

import java.util.List;
import java.util.Optional;

import com.batman.bo.CoronnaVaccine;

public interface ICoronaVaccineMgmtService {
     String registerVaccine(CoronnaVaccine coronnaVaccine);
     Iterable<CoronnaVaccine> registerInBatch(Iterable<CoronnaVaccine> vaccines);
     String deleteById(Long vaccineID);
     String deleteInBatch(List<Long> ids);
     Iterable<CoronnaVaccine> getAllRecords();
     Optional<CoronnaVaccine> getVaccineByID(Long vaccineID);
     String UpdateVaccineDetails(CoronnaVaccine coronnaVaccine);
}
