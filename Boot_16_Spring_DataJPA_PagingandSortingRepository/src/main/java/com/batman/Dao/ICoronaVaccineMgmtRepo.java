package com.batman.Dao;


import org.springframework.data.repository.PagingAndSortingRepository;

import com.batman.bo.CoronnaVaccine;

public interface ICoronaVaccineMgmtRepo extends PagingAndSortingRepository<CoronnaVaccine, Long>{

}
