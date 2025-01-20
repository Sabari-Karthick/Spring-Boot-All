package com.batman.entity;



import org.hibernate.annotations.Parameter;

import com.batman.generator.CustomEmployeeSequenceGenerator;
import com.batman.generator.EmployeeID;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class XEmployee {
	
	@Id
	@EmployeeID( parameters = {
            @Parameter(name = CustomEmployeeSequenceGenerator.INCREMENT_PARAM , value =  "1"),
            @Parameter(name = CustomEmployeeSequenceGenerator.VALUE_PREFIX_PARAMETER , value =  "EMP"),
            @Parameter(name = CustomEmployeeSequenceGenerator.NUMBER_FORMAT_PARAMETER , value =  "%05d"),
	})
	private String employeeId;
	
	private String employeeName;
	
	private Integer age;
	
	private boolean isActive;

}
