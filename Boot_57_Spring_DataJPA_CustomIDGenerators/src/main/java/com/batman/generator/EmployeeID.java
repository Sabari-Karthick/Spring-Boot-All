package com.batman.generator;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import org.hibernate.annotations.IdGeneratorType;
import org.hibernate.annotations.Parameter;

@IdGeneratorType( CustomEmployeeSequenceGenerator.class)
@Retention( RetentionPolicy.RUNTIME)
@Target({ ElementType.FIELD, ElementType.METHOD})
public @interface EmployeeID {
	
	Parameter[] parameters() default {};
	
	String prefix() default "";
}
