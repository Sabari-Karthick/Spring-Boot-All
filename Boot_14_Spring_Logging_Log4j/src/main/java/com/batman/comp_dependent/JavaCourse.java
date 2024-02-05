package com.batman.comp_dependent;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component(value = "java")
public final class JavaCourse implements ICourseDetail {
  private Logger logger = LoggerFactory.getLogger(JavaCourse.class);
	@Override
	public String getCourseContent() {
		logger.debug("Getting Course");
		return "Full Java Course";
	}

	@Override
	public double getCoursePrice() {
		logger.info("Payment Initialized");
		return 3460;
	}

}
