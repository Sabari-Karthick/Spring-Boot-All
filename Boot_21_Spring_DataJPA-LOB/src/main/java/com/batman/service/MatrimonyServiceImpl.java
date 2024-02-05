package com.batman.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.batman.bo.MarriageSeeker;
import com.batman.dao.IMarriageSeekerRepo;
@Service
public class MatrimonyServiceImpl implements IMatrimonyServiceMgmt {
    @Autowired
	private IMarriageSeekerRepo repo;
	
	
	@Override
	public String registerUser(MarriageSeeker seeker) {
		return "SuccessFully Registered with ID:: "+ repo.save(seeker).getId() ;
	}

	@Override
	public Optional<MarriageSeeker> searchSeekerById(Long id) {
		return repo.findById(id);
	}

}
