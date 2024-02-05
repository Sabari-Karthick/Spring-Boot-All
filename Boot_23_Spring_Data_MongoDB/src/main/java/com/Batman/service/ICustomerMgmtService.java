package com.Batman.service;

import java.util.List;

import com.Batman.dto.CustomerDTO;

public interface ICustomerMgmtService {
	String registerString(CustomerDTO dto);

	List<CustomerDTO> getByTeam(String team);

	String updateCustomerByNo(List<Integer> numbers,String team);
	
	
}
