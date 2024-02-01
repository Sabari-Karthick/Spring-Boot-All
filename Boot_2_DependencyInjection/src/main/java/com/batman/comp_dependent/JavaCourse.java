package com.batman.comp_dependent;

import org.springframework.stereotype.Component;

@Component(value = "java")
public final class JavaCourse implements ICourseDetail {

	@Override
	public String getCourseContent() {
		return "Full Java Course";
	}

	@Override
	public double getCoursePrice() {
		return 3460;
	}

}
