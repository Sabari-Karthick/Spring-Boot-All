package com.batman.Dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;
@Repository
@SuppressWarnings("unused")
public class EmployeeDao implements IEmployeeDao {
	@Autowired
	private  JdbcTemplate JDBC_TEMPLATE;//Spring starter projects(Auto Configuration) will take of all the dependencies 
	@Autowired
	private DataSource dataSource;
	
	private static final String Count_Query = "Select count(*) from emp1";
	private static final String Select_Query = "Select ename,esalary,desg from emp1 where desg in(?,?) order by esalary desc";
	private static final String Select_By_Id_Query = "Select ename,esalary,desg from emp1 where eid=?";
	private static final String Insert_Query = "insert into emp1 (ename,esalary,desg) values(?,?,?) ";
	private static final String Update_Query = "update emp1 set esalary=? where desg=?";

	@Override
	public List<Map<String, Object>> getEmployeeDetailsByDesignation(String des1, String des2) {
//		return JDBC_TEMPLATE.queryForList(Select_Query,des1,des2);\
		SimpleJdbcCall call = new SimpleJdbcCall(dataSource).withProcedureName("getEmployeeByDesg");
		HashMap<String, String> hashMap = new HashMap<>();
		hashMap.put("des1", des1);
		hashMap.put("des2", des2);
		 Map<String, Object> execute = call.execute(hashMap);
		 ArrayList<Map<String,Object>> arrayList = new ArrayList<Map<String,Object>>();
		 arrayList.add(execute);
		 return arrayList;
		 
	}

	@Override
	public int getEmployeeCount() {
		return JDBC_TEMPLATE.queryForObject(Count_Query , Integer.class);//(Query,to Which type the result to  be converted) 
	}

	@Override
	public Map<String, Object> getEmployeeByID(int id) {
		return JDBC_TEMPLATE.queryForMap(Select_By_Id_Query,id);
	}

	@Override
	public int insertEmployee(String name, double salary, String designation) {
		return JDBC_TEMPLATE.update(Insert_Query, name,salary,designation);
	}

	@Override
	public int updateEmployeeDetails(double newSalary, String desg) {
		return JDBC_TEMPLATE.update(Update_Query, newSalary, desg);
	}

}
