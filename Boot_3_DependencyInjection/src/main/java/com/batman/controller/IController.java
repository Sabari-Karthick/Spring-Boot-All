package com.batman.controller;

import java.util.List;

import com.batman.vo.EmployeeVO;

public interface IController {
    String save(EmployeeVO vo);
    List<EmployeeVO> findAllEmployees();
    EmployeeVO findById(Integer eid);
    String updateById(Integer eid);
    String deleteById(Integer eid);
}
