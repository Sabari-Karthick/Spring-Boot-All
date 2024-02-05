package com.batman.bean_target;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.batman.comp_dependent.ICourseDetail;
import com.batman.comp_dependent.JavaCourse;
@Component
public class Student {
	@Autowired
	@Qualifier(value = "course")
    private ICourseDetail detail;
	  private Logger logger = LoggerFactory.getLogger(JavaCourse.class);
	
	
	public void prepareExam(String role ) {
		logger.debug("Preparation Started");
		System.out.println("For the exam::"+role);
		System.out.println("Preparation is going with ::"+detail.getCourseContent()+"which is bought at::"+detail.getCoursePrice());
		logger.info("Money payed!!");
		System.out.println("I got placed for the role::"+role);
	}
}
