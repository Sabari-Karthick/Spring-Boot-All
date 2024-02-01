package com.batman.service;

import java.util.List;

import com.batman.dto.EmployeeDTO;


public interface IService {
    String save(EmployeeDTO employee);
    List<EmployeeDTO> findAllEmployees();
    EmployeeDTO findById(Integer eid);
    String updateById(Integer eid);
    String deleteById(Integer eid);
}
