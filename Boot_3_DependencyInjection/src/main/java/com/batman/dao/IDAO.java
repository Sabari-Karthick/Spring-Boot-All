package com.batman.dao;

import java.util.List;

import com.batman.bo.EmployeeBO;


public interface IDAO {
    String save(EmployeeBO bo);
    List<EmployeeBO> findAllEmployees();
    EmployeeBO findById(Integer eid);
    String updateById(Integer eid);
    String deleteById(Integer eid);
}
