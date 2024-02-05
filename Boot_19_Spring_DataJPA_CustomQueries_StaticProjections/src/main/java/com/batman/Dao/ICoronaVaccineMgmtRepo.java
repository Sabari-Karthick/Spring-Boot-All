package com.batman.Dao;



import org.springframework.data.jpa.repository.JpaRepository;

import com.batman.bo.CoronnaVaccine;
import com.batman.type.ReturnView;
import com.batman.type.View;

import java.util.Collection;
import java.util.List;

public interface ICoronaVaccineMgmtRepo extends JpaRepository<CoronnaVaccine, Long>{
	List<ReturnView> findBynameInOrderByPriceDesc(Collection<String> vaccineName);
	<T extends View> List<T> findByCompanyOrderByCompanyDesc(String company,Class<T> clazz);
 
}
