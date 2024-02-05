package com.batman.Dao;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;

import com.batman.bo.CoronnaVaccine;

import java.util.Date;
import java.util.List;

public interface ICoronaVaccineMgmtRepo extends JpaRepository<CoronnaVaccine, Long>{
	
	@Query("From  com.batman.bo.CoronnaVaccine where company=?1")//Ordinal parameter so no @param required
	//@Query("From com.batman.bo.CoronnaVaccine where company=:comp")
//	List<CoronnaVaccine> searchByCompany(@Param("comp") String vendor);
	List<CoronnaVaccine> searchByCompany(String vendor);
	
	
	@Query("From com.batman.bo.CoronnaVaccine where price between :price1 and :price2 order by price")
	List<CoronnaVaccine> searchWithinPrice(Double price1,Double price2); 
	
	@Modifying// to specify non-select operations
	@Query("Update  com.batman.bo.CoronnaVaccine set price = price + :value where company=:company")//named parameter cannot strt with value
	int updatePriceByCompany(String company,Double value);
	
	@Query(value="Select Now() from coronna_vaccine",nativeQuery = true)
	List<Date> getSystemDate();
 
}
