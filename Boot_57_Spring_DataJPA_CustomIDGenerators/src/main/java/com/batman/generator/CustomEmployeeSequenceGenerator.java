package com.batman.generator;


import java.io.Serializable;
import java.math.BigInteger;
import java.time.Year;

import org.hibernate.type.Type;
import org.hibernate.type.descriptor.java.spi.JavaTypeBasicAdaptor;
import org.hibernate.type.descriptor.jdbc.NumericJdbcType;
import org.hibernate.type.internal.NamedBasicTypeImpl;
import org.springframework.beans.factory.annotation.Autowired;

import com.fasterxml.jackson.databind.PropertyNamingStrategies;

import jakarta.persistence.EntityManager;
import lombok.extern.slf4j.Slf4j;

import java.util.Properties;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.boot.MappingException;
import org.hibernate.engine.spi.SharedSessionContractImplementor;
import org.hibernate.id.enhanced.SequenceStyleGenerator;
import org.hibernate.internal.util.config.ConfigurationHelper;
import org.hibernate.service.ServiceRegistry;

@Slf4j
public class CustomEmployeeSequenceGenerator extends SequenceStyleGenerator {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private static final String GET_SEQUENCE_QUERY = "SELECT nextval('seq_:')";

	public static final String VALUE_PREFIX_PARAMETER = "valuePrefix";
	public static final String VALUE_PREFIX_DEFAULT = "X_";
	private String valuePrefix;

	public static final String NUMBER_FORMAT_PARAMETER = "numberFormat";
	public static final String NUMBER_FORMAT_DEFAULT = "%d";
	private String numberFormat;

	public static final String INCREMENT_PARAM = "increment_size";

	public static final int DEFAULT_INCREMENT_SIZE = 1;

	@Autowired
	private EntityManager entityManager;

	/**
	 * called when Hibernate needs a primary key value to persist a new entity.
	 */
	@Override
	public Serializable generate(SharedSessionContractImplementor session, Object object) throws HibernateException {
		String generatedIdValue = valuePrefix + String.format(numberFormat, super.generate(session, object));
		log.debug("Value Prefix {} and number format :: {}", valuePrefix, numberFormat);
		log.info("Genereated ID Value :: {}", generatedIdValue);
		return generatedIdValue;
	}

	/**
	 * Hibernate calls the configure method when it instantiates a
	 * CustomSequenceGenerator All parameters are part of the Properties params
	 * object. You can use the ConfigurationHelper class to get a parameter by its
	 * name and to use a default value for undefined parameters. These params are
	 * sent from the Entity
	 * 
	 */

	@Override
	public void configure(Type type, Properties params, ServiceRegistry serviceRegistry) throws MappingException {
		Type idType = new NamedBasicTypeImpl<>(new JavaTypeBasicAdaptor<>(Long.class), NumericJdbcType.INSTANCE,
				"long"); // Hibernate Cannot Handle String Sequence
//		params.put(INCREMENT_PARAM, DEFAULT_INCREMENT_SIZE);
//    	Type idType = (Type) LongJavaType.INSTANCE;
		super.configure(idType, params, serviceRegistry);
		valuePrefix = ConfigurationHelper.getString(VALUE_PREFIX_PARAMETER, params, VALUE_PREFIX_DEFAULT);
		numberFormat = ConfigurationHelper.getString(NUMBER_FORMAT_PARAMETER, params, NUMBER_FORMAT_DEFAULT);
	}

	public String getNextSequenceNumber(Class<?> clazz, String fieldName, String prefix) {

		if (clazz == null) {
			throw new IllegalArgumentException("The class name for auto Number is empty or null.");
		}
		String objectName = clazz.getName();
		String className = objectName.substring(objectName.lastIndexOf('.') + 1);
		String sequenceName = className + "_" + fieldName;
		String translatedClassName = PropertyNamingStrategies.SnakeCaseStrategy.INSTANCE.translate(sequenceName);
		String autoNumberSequenceQuery = GET_SEQUENCE_QUERY.replaceFirst(":", translatedClassName);

		String nextAutoNumber = "";
		if (StringUtils.isBlank(fieldName)) {
			throw new IllegalArgumentException("The value of field name for auto Number is empty or null.");
		}
		if (StringUtils.isBlank(objectName)) {
			throw new IllegalArgumentException("The value of object name for auto Number is empty or null.");
		}
		if (StringUtils.isBlank(prefix)) {
			throw new IllegalArgumentException("The value of prefix for auto Number is empty or null.");
		}

		// making the prefix of the format {EntityName short form}+{Year}
		int year = Year.now().getValue();
		prefix += year;

		BigInteger nextNumber = (BigInteger) entityManager.createNativeQuery(autoNumberSequenceQuery).getSingleResult();
		nextAutoNumber = frameAutoNumber(nextNumber, prefix);
		return nextAutoNumber;
	}

	private String frameAutoNumber(BigInteger nextFreeNumber, String prefix) {
		String freeNumber = String.valueOf(nextFreeNumber);
//		if (LENGTH > 0) {
//			freeNumber = String.format("%0" + LENGTH + "d", nextFreeNumber);
//		}
		freeNumber = String.format("%0" + 5 + "d", nextFreeNumber);
		return addPrefixSuffix(prefix, freeNumber);
	}

	private static String addPrefixSuffix(String prefix, String generatedString) {
		if (StringUtils.isBlank(prefix)) {
			return generatedString;
		} else {
			return prefix + generatedString;
		}
	}

}
