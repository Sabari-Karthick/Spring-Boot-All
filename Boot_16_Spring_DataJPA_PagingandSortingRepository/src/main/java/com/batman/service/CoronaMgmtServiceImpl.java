package com.batman.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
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
	public Iterable<CoronnaVaccine> fetchDetails(boolean asc, String... properties) {
         
		
		Sort sort = Sort.by(asc?Direction.ASC:Direction.DESC,properties);
		
		return repo.findAll(sort);
	}

	@Override
	public Iterable<CoronnaVaccine> fetchByPageNumber(int pageNumber, int pageSize, boolean asc, String property) {
        
		Pageable pageRequest = PageRequest.of(pageNumber, pageSize, asc?Direction.ASC:Direction.DESC, property);
		Page<CoronnaVaccine> page = repo.findAll(pageRequest);
		return page.getContent();
	
	
	}

	@Override
	public void fetchByPageSize(int pageSize) {
       long pageCount = repo.count()/pageSize;
       for(int i=0;i<=pageCount;i++) {
    	   Pageable pageRequest = PageRequest.of(i, pageSize);
    	   Page<CoronnaVaccine> page = repo.findAll(pageRequest);
    	   page.forEach(System.out::println);
    	   System.out.println("Page ::"+(i+1)+" OF "+(pageCount+1));
       }
	}

	


	

}
