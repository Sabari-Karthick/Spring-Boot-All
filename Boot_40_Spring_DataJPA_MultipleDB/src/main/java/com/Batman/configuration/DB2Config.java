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
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(entityManagerFactoryRef = "getLCEMF2",transactionManagerRef = "db2TM",basePackages = "com.Batman.repo")//bean name is the methodname
public class DB2Config {
	// DataSource
	// EntityManagerFactory
	// TransactionManagement

	@Bean
	@Primary
	@ConfigurationProperties(prefix = "db2.datasource")
	public DataSource getDB2DataSource() {
		return DataSourceBuilder.create().build();
	}

	@Bean
	@Primary
	@ConfigurationProperties(prefix = "db2.datasource")
	public LocalContainerEntityManagerFactoryBean getLCEMF2(EntityManagerFactoryBuilder emfb) {
		HashMap<String, Object> properties = new HashMap<>();
		
		properties.put("hibernate.hbm2ddl.auto", "update");
		properties.put("hibernate.dialect",	"org.hibernate.dialect.PostgreSQL10Dialect");
		properties.put("hibernate.show_sql", "true");
		properties.put("hibernate.format_sql", "true");
		
		
		return emfb.dataSource(getDB2DataSource()).properties(properties).packages("com.Batman.model.Product").persistenceUnit("test").build();
	}
	
	@Bean
	@Primary
	public PlatformTransactionManager db2TM(@Qualifier("getLCEMF2") EntityManagerFactory emf) {
		return new JpaTransactionManager(emf);
	}

}
