package com.batman.generator;

import java.lang.reflect.Member;
import java.time.Year;
import java.util.EnumSet;

import org.hibernate.HibernateException;
import org.hibernate.engine.spi.SharedSessionContractImplementor;
import org.hibernate.generator.BeforeExecutionGenerator;
import org.hibernate.generator.EventType;
import org.hibernate.generator.EventTypeSets;

import ch.qos.logback.core.util.StringUtil;

import static org.hibernate.internal.util.ReflectHelper.getPropertyType;

public class EmployeeIDGenerator implements BeforeExecutionGenerator {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String prefix;

	public EmployeeIDGenerator(EmployeeID config, Member idMember) {

		final Class<?> propertyType = getPropertyType(idMember);

		if (!String.class.isAssignableFrom(propertyType)) {
			throw new HibernateException(
					"Unanticipated return type [" + propertyType.getName() + "] for FanId conversion");
		}

		String idPrefix = config.prefix();
		this.prefix = idPrefix;
	}

	@Override
	public EnumSet<EventType> getEventTypes() {
		return EventTypeSets.INSERT_ONLY;
	}

	@Override
	public Object generate(SharedSessionContractImplementor session, Object owner, Object currentValue,
			EventType eventType) {
		String modifiedPrefix = prefix;
		if (StringUtil.notNullNorEmpty(prefix)) {
			int year = Year.now().getValue();
			modifiedPrefix =  prefix + year;
		}
		return frameAutoNumber(null, modifiedPrefix);
	}

	private String frameAutoNumber(Number nextFreeNumber, String prefix) {
		String freeNumber = String.valueOf(nextFreeNumber);
		freeNumber = String.format("%05d", nextFreeNumber);
		return addPrefixSuffix(prefix, freeNumber);
	}

	private static String addPrefixSuffix(String prefix, String generatedString) {
		if (StringUtil.isNullOrEmpty(prefix)) {
			return generatedString;
		} else {
			return prefix + generatedString;
		}
	}

}
