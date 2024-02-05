package com.batman.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.batman.bo.Appoinment;
import com.batman.dao.IAppintMgmtDAO;
@Service
public class AppointMgmtServiceImpl implements IAppointMgmtService {
    @Autowired
	private IAppintMgmtDAO repo;

	@Override
	public String bookAppointment(Appoinment appoinment) {
		Integer appoinmentID = repo.save(appoinment).getAppoinmentID();
		if(appoinmentID!=null) {
			return "SuccessFully Booked"+appoinmentID;
		}
		return "Failed To BOOk!!";
	}

	@Override
	public List<Appoinment> getAllApointments() {
		return repo.findAll();
	}
	
}
