package com.Batman.configuration;

import java.util.HashMap;

import javax.persistence.EntityManagerFactory;
import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(entityManagerFactoryRef = "getLCEMF",transactionManagerRef = "db1TM",basePackages = "com.Batman.dao")//bean name is the methodname
public class DB1Config {
	// DataSource
	// EntityManagerFactory
	// TransactionManagement

	@Bean
	@ConfigurationProperties(prefix = "db1.datasource")
	public DataSource getDB1DataSource() {
		return DataSourceBuilder.create().build();
	}

	@Bean
	@ConfigurationProperties(prefix = "db1.datasource")
	public LocalContainerEntityManagerFactoryBean getLCEMF(EntityManagerFactoryBuilder emfb) {
		HashMap<String, Object> properties = new HashMap<>();
		
		properties.put("hibernate.hbm2ddl.auto", "update");
		properties.put("hibernate.dialect",	"org.hibernate.dialect.MySQL8Dialect");
		properties.put("hibernate.show_sql", "true");
		properties.put("hibernate.format_sql", "true");
		
		
		return emfb.dataSource(getDB1DataSource()).properties(properties).packages("com.Batman.model.Customer").persistenceUnit("stud").build();
	}
	
	@Bean
	public PlatformTransactionManager db1TM(@Qualifier("getLCEMF") EntityManagerFactory emf) {
		return new JpaTransactionManager(emf);
	}

}
