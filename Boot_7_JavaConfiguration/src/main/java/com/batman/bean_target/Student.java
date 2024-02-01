package com.batman.bean_target;

import javax.annotation.Resource;
import javax.inject.Named;


import com.batman.comp_dependent.ICourseDetail;
@Named("student")
public class Student {
	@Resource(name = "course")
    private ICourseDetail detail;
	
	
	public void prepareExam(String role ) {
		System.out.println("For the exam::"+role);
		System.out.println("Preparation is going with ::"+detail.getCourseContent()+"which is bought at::"+detail.getCoursePrice());
		System.out.println("I got placed for the role::"+role);
	}
}
