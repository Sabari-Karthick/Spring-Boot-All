package com.batman.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.batman.entity.XEmployee;

public interface IEmployeeRepo extends JpaRepository<XEmployee, String>{

}
