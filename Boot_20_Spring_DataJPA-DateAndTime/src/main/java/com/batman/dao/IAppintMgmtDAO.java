package com.batman.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.batman.bo.Appoinment;
@Repository
public interface IAppintMgmtDAO extends JpaRepository<Appoinment, Integer>{

}
