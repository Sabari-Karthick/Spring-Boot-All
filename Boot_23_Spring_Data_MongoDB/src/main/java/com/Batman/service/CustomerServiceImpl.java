package com.Batman.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Batman.dao.CustomerRepo;
import com.Batman.documents.Customer;
import com.Batman.dto.CustomerDTO;

@Service
public class CustomerServiceImpl implements ICustomerMgmtService {

	@Autowired
	private CustomerRepo repo; 
	
	
	@Override
	public String registerString(CustomerDTO dto) {
              
		Customer document = new Customer();
		BeanUtils.copyProperties(dto, document);
		 document = repo.insert(document);
		 if(document.getId()!=null) {
			 return "SuccessFully Registered with Id:: "+document.getId();
		 }
		 return "Failed To Insert!!";
	}


	@Override
	public List<CustomerDTO> getByTeam(String team) {
		List<Customer> list = repo.findByCaddr(team);
		ArrayList<CustomerDTO> list2 = new ArrayList<>();
		for(Customer customer : list) {
			CustomerDTO dto = new CustomerDTO();
			BeanUtils.copyProperties(customer, dto);
			list2.add(dto);
		}
		
		return list2;
	}


	@Override
	public String updateCustomerByNo(List<Integer> numbers, String team) {
		List<Customer> list = repo.findByCnoIn(numbers);
		list.forEach(player ->player.setCaddr(team));
		List<Customer> list2 = repo.saveAll(list);
		if(list2 != null) {
			return "Successfully Updated!!";
		}
		return "Failed to update";
	}

}
