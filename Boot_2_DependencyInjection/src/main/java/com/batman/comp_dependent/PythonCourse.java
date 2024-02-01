package com.batman.comp_dependent;

import org.springframework.stereotype.Component;

@Component(value = "python")
public final class PythonCourse implements ICourseDetail {
	
	@Override
	public String getCourseContent() {
		return "Full Python Course";
	}

	@Override
	public double getCoursePrice() {
		return 3960;
	}

}
