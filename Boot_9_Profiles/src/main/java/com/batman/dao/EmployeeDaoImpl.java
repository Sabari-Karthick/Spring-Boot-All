package com.batman.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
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
   private static final String  SELECT_BY_JOB_QUERY = "select name,role,loc,salary,deptno from workers where role=?";
	@Autowired
	private DataSource dataSource;
	@Override
	public List<EmployeeBO> getEmployeeByRole(String role) {
		List<EmployeeBO> employeeBOs = null;
		EmployeeBO bo = null;
	   try(Connection con = dataSource.getConnection(); PreparedStatement pstmt = con.prepareStatement(SELECT_BY_JOB_QUERY) ){
		   employeeBOs = new ArrayList<EmployeeBO>();
		   pstmt.setString(1, role);
		   ResultSet rs = pstmt.executeQuery();
		   while (rs.next()) {
			   bo = new EmployeeBO();
			   bo.setName(rs.getString(1));
			   bo.setRole(rs.getString(2));
			   bo.setLoc(rs.getString(3));
			   bo.setSalary(rs.getInt(4));
			   bo.setDeptNo(rs.getInt(5));
			   employeeBOs.add(bo);
		}
		   
	   }catch (Exception e) {
		   e.printStackTrace();
	}
		return employeeBOs;
	}

	
}
