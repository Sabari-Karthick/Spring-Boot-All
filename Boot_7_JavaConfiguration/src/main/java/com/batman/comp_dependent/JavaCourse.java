package com.batman.comp_dependent;

import javax.inject.Named;

@Named("java")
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
