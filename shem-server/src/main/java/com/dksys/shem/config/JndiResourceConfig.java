package com.dksys.shem.config;

import javax.naming.NamingException;
import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.jndi.JndiObjectFactoryBean;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Configuration
@Profile("!local")
public class JndiResourceConfig
{
	@Value("${datasource.jndi.insa}")
	private String insaJndiName;
	
	@Value("${datasource.jndi.shem}")
	private String shemJndiName;
	
	@Bean(name="shemDataSource")
	@Primary
    public DataSource shemDataSource() throws IllegalArgumentException, NamingException
    {
		log.debug("jndiName : {}", shemJndiName);
        JndiObjectFactoryBean bean = new JndiObjectFactoryBean();	// create JNDI data source
        bean.setJndiName(shemJndiName);								// jndiDataSource is name of JNDI data source 
        bean.setProxyInterface(DataSource.class);
        bean.setLookupOnStartup(false);
        bean.afterPropertiesSet();
        return (DataSource) bean.getObject();
    }
	
	@Bean(name="insaDataSource")
    public DataSource insaDataSource() throws IllegalArgumentException, NamingException
    {
		log.debug("jndiName : {}", insaJndiName);
        JndiObjectFactoryBean bean = new JndiObjectFactoryBean();	// create JNDI data source
        bean.setJndiName(insaJndiName);								// jndiDataSource is name of JNDI data source 
        bean.setProxyInterface(DataSource.class);
        bean.setLookupOnStartup(false);
        bean.afterPropertiesSet();
        return (DataSource) bean.getObject();
    }
	

}
