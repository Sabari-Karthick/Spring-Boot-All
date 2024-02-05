package com.batman.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.batman.Dao.ICoronaVaccineMgmtRepo;
import com.batman.bo.CoronnaVaccine;



@Service(value = "service")
public class CoronaMgmtServiceImpl implements ICoronaVaccineMgmtService {
    @Autowired
	private ICoronaVaccineMgmtRepo repo;
	
	@Override
	public String registerVaccine(CoronnaVaccine coronnaVaccine) {
		CoronnaVaccine savedVaccine   = null;
		if(coronnaVaccine != null)
		 savedVaccine=repo.save(coronnaVaccine);//return type is the entity itself
		
		return savedVaccine!=null?"Vaccine Registered":"Failed to Reegistered";
	}

	@Override
	public Iterable<CoronnaVaccine> registerInBatch(Iterable<CoronnaVaccine> vaccines){// Any iterable object  like list
		if(vaccines != null)
			return repo.saveAll(vaccines);
		else
		   throw new IllegalArgumentException("Insertion Failed....");
	}

	@Override
	public String deleteById(Long vaccineID) {
		if(repo.existsById(vaccineID)) {
	     	repo.deleteById(vaccineID);
		    return "SuccessFully Deleted...";
		}else {
			return "Try Again...";
		}
	}

	@Override
	public Iterable<CoronnaVaccine> getAllRecords() {
		return repo.findAll();
	}

	@Override
	public Optional<CoronnaVaccine> getVaccineByID(Long vaccineID) {//Optional is used only with one object 
		return repo.findById(vaccineID);
		
	}

	@Override
	public String UpdateVaccineDetails(CoronnaVaccine coronnaVaccine) {
		CoronnaVaccine updatedVaccine   = null;
		if(coronnaVaccine != null)
		 updatedVaccine=repo.save(coronnaVaccine);
		
		return updatedVaccine!=null?"Vaccine Updated":"Failed to Update";
	}

	@Override
	public String deleteInBatch(List<Long> ids) {
		StringBuilder sb = new StringBuilder();
		StringBuilder sb2 = new StringBuilder();
		String result = "";
		boolean flag1 = false,flag2 =false;
		for (Long id : ids) {
			if(repo.existsById(id)) {
				flag1 = true;
				repo.deleteById(id);
				sb.append(id+" ");
			}else {
				flag2 = true;
				sb2.append(id+" ");
			}
		}
		if(flag1) {
			result+="Records Deleted for IDs::"+sb.toString();
		}
		if(flag2) {
			result+="Records not available for IDs::"+sb2.toString();
		}
		return result;
	}

}
