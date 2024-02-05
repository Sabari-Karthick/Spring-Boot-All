package com.batman.Dao;


import org.springframework.data.jpa.repository.JpaRepository;

import com.batman.bo.CoronnaVaccine;

public interface ICoronaVaccineMgmtRepo extends JpaRepository<CoronnaVaccine, Long>{

}
