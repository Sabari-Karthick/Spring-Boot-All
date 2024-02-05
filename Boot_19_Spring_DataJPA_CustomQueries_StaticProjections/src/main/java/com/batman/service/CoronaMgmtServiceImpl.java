package com.batman.service;


import java.util.Collection;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.ParameterMode;
import javax.persistence.StoredProcedureQuery;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.batman.Dao.ICoronaVaccineMgmtRepo;
import com.batman.bo.CoronnaVaccine;
import com.batman.type.ReturnView;
import com.batman.type.View;



@Service(value = "service")
public class CoronaMgmtServiceImpl implements ICoronaVaccineMgmtService {
    @Autowired
	private ICoronaVaccineMgmtRepo repo;
    
    @Autowired
    private EntityManager manager;

	@Override
	public List<ReturnView> searchInNames(Collection<String> vaccineNames) {
		return repo.findBynameInOrderByPriceDesc(vaccineNames);
	}

	@Override
	public <T extends View> List<T> searchByCompany(String company, Class<T> clazz) {
		return repo.findByCompanyOrderByCompanyDesc(company, clazz);
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<CoronnaVaccine> findVaccineWithinPrice(Double price1, Double price2) {
		StoredProcedureQuery query = manager.createStoredProcedureQuery("GET_VACCINE_WITHIN_PRICE", CoronnaVaccine.class);
		query.registerStoredProcedureParameter(1, Double.class, ParameterMode.IN);
		query.registerStoredProcedureParameter(2, Double.class, ParameterMode.IN);
		query.setParameter(1, price1);
		query.setParameter(2, price2);
		return query.getResultList();
	}

	

}
