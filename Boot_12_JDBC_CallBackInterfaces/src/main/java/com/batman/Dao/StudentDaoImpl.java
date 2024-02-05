package com.batman.Dao;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapperResultSetExtractor;
import org.springframework.stereotype.Repository;

import com.batman.bo.StudentBO;
@Repository
public class StudentDaoImpl implements IStudentDao {
    private static final String Insert_Query = "insert into studentinfo(sname,average,grade,remarks) values(?,?,?,?)";
	private static final String GET_Student_By_ID = "select sno,name,avg,grade,remark from studentinfo where sno=?";
	private static final String Get_All_Students = "select sno,name,avg,grade,remark from studentinfo";
	private static final String Get_Students_BY_Remarks = "select sno,name,avg,grade,remark from studentinfo where remark in(?,?) order by grade";
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	@Override
	public int insertStudentRecord(StudentBO bo) {
		return jdbcTemplate.update(Insert_Query, bo.getName(),bo.getAvg(),bo.getGrade(),bo.getRemark());
	}

	@Override
	public StudentBO getStudentById(int id) {
//		return jdbcTemplate.queryForObject(GET_Student_By_ID,(rs,rowNum) ->{//Row_mapper Interface 
//				StudentBO studentBO = new StudentBO();
//				studentBO.setSno(rs.getInt(1));
//				studentBO.setName(rs.getString(2));
//				studentBO.setAvg(rs.getDouble(3));
//				studentBO.setGrade(rs.getString(4));
//				studentBO.setRemark(rs.getString(5));
//				return studentBO;
//			}
//		, id);
		return jdbcTemplate.queryForObject(GET_Student_By_ID, new BeanPropertyRowMapper<StudentBO>(StudentBO.class),id);//Bean row_mapper an implementation class for row_mapper which will do the above work
	    //->default implementation class is :: BeanPropertyRowMapper. This class will take care of copying the record from ResultSet to BO. 
		//Expectation : colnames in dbTable and BO properties/fieldname should be same.
	}

	
	@Override
	public List<StudentBO> getAllStudents() {
//		return jdbcTemplate.query(Get_All_Students, (rs,rowNum)->{//Row_Mapper Interface
//			
//			StudentBO studentBO = new StudentBO();
//			studentBO.setSno(rs.getInt(1));
//			studentBO.setName(rs.getString(2));
//			studentBO.setAvg(rs.getDouble(3));
//			studentBO.setGrade(rs.getString(4));
//			studentBO.setRemark(rs.getString(5));
//			
//			return studentBO;
//		});
		return jdbcTemplate.query(Get_All_Students, new BeanPropertyRowMapper<StudentBO>(StudentBO.class));
	}

	@Override
	public List<StudentBO> getStudentByRemark(String rm1, String rm2) {//Result set extractor to do the above job ->which gives the rs and we need to process //extractData(ResultSet rs)
		return jdbcTemplate.query(Get_Students_BY_Remarks,new RowMapperResultSetExtractor<StudentBO>(new BeanPropertyRowMapper<StudentBO>(StudentBO.class)),rm1,rm2);
	  //->RowMapperResultSetExtractor -> The implementation class for resultset_extracter
	}

}
