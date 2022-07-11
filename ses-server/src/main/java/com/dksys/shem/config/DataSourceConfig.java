package com.dksys.shem.config;

import javax.sql.DataSource;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.datasource.lookup.JndiDataSourceLookup;
import org.springframework.jndi.JndiObjectFactoryBean;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

@Configuration
public class DataSourceConfig
{
	@Bean(name="hikariConfig")
	@Primary
	@ConfigurationProperties(prefix="spring.datasource.hikari")
	public HikariConfig hikariConfig()
	{
		return new HikariConfig();
	}
	
	@Bean(name="dataSource")
	@Primary
	public DataSource dataSource() throws Exception
	{
		return new HikariDataSource(hikariConfig());
	}

/*	
	@Bean(name="dataSource")
	@Primary
	public DataSource jndiDataSource() throws Exception
	{
		String jndiName = "DASSET";
//		return new JndiDataSourceLookup().getDataSource(jndiName);
		
		JndiObjectFactoryBean bean = new JndiObjectFactoryBean();    
//        bean.setJndiName("java:/comp/env/j4s");	tomcat
        bean.setJndiName(jndiName);
        bean.setProxyInterface(DataSource.class);
        bean.setLookupOnStartup(false);
        bean.afterPropertiesSet();
        
        return (DataSource) bean.getObject();
	}
	*/
}
