package com.batman.Dao;

import org.springframework.data.repository.CrudRepository;

import com.batman.bo.CoronnaVaccine;

public interface ICoronaVaccineMgmtRepo extends CrudRepository<CoronnaVaccine, Long> {

}
