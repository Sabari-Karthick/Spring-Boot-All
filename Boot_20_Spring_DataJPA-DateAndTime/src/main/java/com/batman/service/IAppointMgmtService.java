package com.batman.service;

import java.util.List;

import com.batman.bo.Appoinment;

public interface IAppointMgmtService {
   public String bookAppointment(Appoinment appoinment);
   List<Appoinment> getAllApointments();
}
