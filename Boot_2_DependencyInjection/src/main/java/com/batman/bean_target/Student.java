package com.batman.bean_target;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.batman.comp_dependent.ICourseDetail;

@Component(value = "student")
public class Student {
	@Autowired
	@Qualifier("course")
	//@Qualifier("${course.choose}")
    private ICourseDetail detail;
	
	
	public void prepareExam(String role ) {
		System.out.println("For the exam::"+role);
		System.out.println("Preparation is going with ::"+detail.getCourseContent()+"which is bought at::"+detail.getCoursePrice());
		System.out.println("I got placed for the role::"+role);
	}
}
