package com.batman.dao;

import java.sql.Connection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import com.batman.bo.EmployeeBO;
@Profile(value = "dev")
@Repository(value = "dao")
public class EmployeeDaoImpl implements IDAO{
   private static final String  INSERT_QUERY = "insert into employe (ename,eage,eaddress) values(?,?,?)";
   private static final String  SELECT_ALL_QUERY = "select eid,ename,eage,eaddress from employe";
	@Autowired
	private DataSource dataSource;

	@Override
	public String save(EmployeeBO bo) {
	  int 	rowsAffected = 0;
		try(Connection connection = dataSource.getConnection(); PreparedStatement ptsmt = connection.prepareStatement(INSERT_QUERY)){
			ptsmt.setString(1, bo.getEname());
			ptsmt.setInt(2, bo.getEage());
			ptsmt.setString(3, bo.getEloc());
		   rowsAffected  = ptsmt.executeUpdate();
			
		}
		catch (SQLException se) {
			se.printStackTrace();
			return "error";
		}
		return rowsAffected == 1 ? "Success":"Failed";
	}

	@Override
	public List<EmployeeBO> findAllEmployees() {
		System.out.println(dataSource.toString());
		List<EmployeeBO> employeeBOs = null;
		EmployeeBO bo = null;
		try(Connection connection = dataSource.getConnection(); PreparedStatement ptsmt = connection.prepareStatement(SELECT_ALL_QUERY)){
			employeeBOs = new ArrayList<EmployeeBO>();
			ResultSet resultSet = ptsmt.executeQuery();
			while(resultSet.next()) {
				bo = new EmployeeBO();
				bo.setEid(resultSet.getInt("eid"));
				bo.setEname(resultSet.getString("ename"));
				bo.setEage(resultSet.getInt("eage"));
				bo.setEloc(resultSet.getString("eaddress"));
				employeeBOs.add(bo);
			}
		}catch (SQLException se) {
			se.printStackTrace();
		}
		return employeeBOs;
	}

	@Override
	public EmployeeBO findById(Integer eid) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String updateById(Integer eid) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String deleteById(Integer eid) {
		// TODO Auto-generated method stub
		return null;
	}

}
