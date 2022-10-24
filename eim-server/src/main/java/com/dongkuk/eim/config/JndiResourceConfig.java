package com.dongkuk.eim.config;

import javax.naming.NamingException;
import javax.sql.DataSource;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.FactoryBean;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.jndi.JndiObjectFactoryBean;

import lombok.extern.slf4j.Slf4j;

@Configuration
@Profile("!local")
public class JndiResourceConfig {
	private final Logger log = LogManager.getLogger(this.getClass());

	@Value("${spring.datasource.primary.jndi-name:SHEM_EIM}")
	private String eimJndiName;

	@Value("${spring.datasource.primary.jndi-name:SHEM_MAIN}")
	private String mainJndiName;

	@Value("${spring.datasource.secondary.jndi-name:INSA}")
	private String insaJndiName;

	@Bean(name = "eimDataSource")
	@Primary
	public DataSource eimDataSource() throws IllegalArgumentException, NamingException {
		log.debug("jndiName : {}", eimJndiName);
		JndiObjectFactoryBean bean = new JndiObjectFactoryBean();    // create JNDI data source
		bean.setJndiName(eimJndiName);                                // jndiDataSource is name of JNDI data source
		bean.setProxyInterface(DataSource.class);
		bean.setLookupOnStartup(false);
		bean.afterPropertiesSet();
		return (DataSource) bean.getObject();
	}

	@Bean(name = "mainDataSource")
	@Primary
	public DataSource mainDataSource() throws IllegalArgumentException, NamingException {
		log.debug("jndiName : {}", mainJndiName);
		JndiObjectFactoryBean bean = new JndiObjectFactoryBean();    // create JNDI data source
		bean.setJndiName(mainJndiName);                                // jndiDataSource is name of JNDI data source
		bean.setProxyInterface(DataSource.class);
		bean.setLookupOnStartup(false);
		bean.afterPropertiesSet();
		return (DataSource) bean.getObject();
	}

	@Bean(name = "insaDataSource")
	public DataSource insaDataSource() throws IllegalArgumentException, NamingException {
		log.debug("jndiName : {}", insaJndiName);
		JndiObjectFactoryBean bean = new JndiObjectFactoryBean();    // create JNDI data source
		bean.setJndiName(insaJndiName);                                // jndiDataSource is name of JNDI data source
		bean.setProxyInterface(DataSource.class);
		bean.setLookupOnStartup(false);
		bean.afterPropertiesSet();
		return (DataSource) bean.getObject();
	}

//	@Bean(name="eimDataSource")
//	@Primary
//	@ConfigurationProperties(prefix="spring.datasource.primary")
//	public FactoryBean primaryDataSource() {
//	    return new JndiObjectFactoryBean();
//	}
//
//	@Bean(name="insaDataSource")
//	@ConfigurationProperties(prefix="spring.datasource.secondary")
//	public FactoryBean secondaryDataSource() {
//	    return new JndiObjectFactoryBean();
//	}


}
