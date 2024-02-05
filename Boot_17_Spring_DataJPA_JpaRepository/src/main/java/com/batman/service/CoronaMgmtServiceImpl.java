package com.batman.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import com.batman.Dao.ICoronaVaccineMgmtRepo;
import com.batman.bo.CoronnaVaccine;



@Service(value = "service")
public class CoronaMgmtServiceImpl implements ICoronaVaccineMgmtService {
    @Autowired
	private ICoronaVaccineMgmtRepo repo;

	@Override
	public List<CoronnaVaccine> searchAllVaccinesByGivenData(CoronnaVaccine vaccine, boolean ascOrder,
			String... properties) {
		Example<CoronnaVaccine> example = Example.of(vaccine);
		Sort sort = Sort.by(ascOrder?Direction.ASC:Direction.DESC,properties);
		List<CoronnaVaccine> list = repo.findAll(example,sort);
		return list;
	}

	@Override
	public CoronnaVaccine getVaccineById(Long id) {
		return repo.getReferenceById(id);
	}

	@Override
	public String deleteByBatch(Iterable<Long> ids) {
		List<CoronnaVaccine> list = repo.findAllById(ids);
		if(list.size()!=0)
		{
			repo.deleteAllInBatch(list);
			return "Successfully Deleted :"+list.size()+" Records";
		}
		return "Records Not found";
	}

	


	

}
