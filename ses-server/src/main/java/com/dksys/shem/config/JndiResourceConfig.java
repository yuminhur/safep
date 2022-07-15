package com.dksys.shem.config;

import javax.naming.NamingException;
import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.jndi.JndiObjectFactoryBean;
import org.springframework.jndi.JndiTemplate;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Configuration
@Profile("!local")
public class JndiResourceConfig
{
	@Value("${spring.datasource.jndi-name}")
	private String jndiName;
//	
//	@Value("${spring.datasource.driver-class-name}")
//	private String driverClassName;
//	
//	@Value("${spring.datasource.url}")
//	private String jdbcUrl;
//	
//	@Value("${spring.datasource.username}")
//	private String username;
//	
//	@Value("${spring.datasource.password}")
//	private String password;

	/*
	@Bean
	public TomcatServletWebServerFactory tomcatFactory()
	{
		return new TomcatServletWebServerFactory() {
			@Override
			protected TomcatWebServer getTomcatWebServer(Tomcat tomcat) {
				tomcat.enableNaming();
				return super.getTomcatWebServer(tomcat);
			}
			
			@Override
			protected void postProcessContext(Context context) {
				context.getNamingResources().addResource(getResource());
			}
		};
	}
	
	public ContextResource getResource()
	{
		ContextResource resource = new ContextResource();
		resource.setName("java:comp/env/" + jndiName); // 사용될 jndi 이름
		resource.setType("javax.sql.DataSource");
		resource.setAuth("Container");
		resource.setProperty("factory", "org.apache.commons.dbcp2.BasicDataSourceFactory");
		
		log.debug("driverClassName : {}", driverClassName);
		log.debug("jdbcUrl : {}", jdbcUrl);
		log.debug("username : {}", username);
		log.debug("password : {}", password);
		log.debug("jndiName : {}", jndiName);
		
		// datasource 정보
		resource.setProperty("driverClassName", driverClassName);
		resource.setProperty("url"            , jdbcUrl);
		resource.setProperty("username"       , username);
		resource.setProperty("password"       , password);
		
//		resource.setType("org.apache.tomcat.jdbc.pool.DataSource");
//		resource.setName(databaseProperties().getJndiName());
//		resource.setProperty("factory", "org.apache.tomcat.jdbc.pool.DataSourceFactory");
//		resource.setProperty("driverClassName", databaseProperties().getDriverClassName());
//		resource.setProperty("url", databaseProperties().getUrl());
//		resource.setProperty("password", databaseProperties().getUsername());
//		resource.setProperty("username", databaseProperties().getPassword());

		
		return resource;
	}
	*/
	@Bean(name="dataSource")
    public DataSource jndiDataSource() throws IllegalArgumentException, NamingException
    {
		log.debug("jndiName : {}", jndiName);
        JndiObjectFactoryBean bean = new JndiObjectFactoryBean();	// create JNDI data source
//        bean.setJndiName("java:/comp/env/" + jndiName);			// jndiDataSource is name of JNDI data source 
        bean.setJndiName(jndiName);			// jndiDataSource is name of JNDI data source 
        bean.setProxyInterface(DataSource.class);
        bean.setLookupOnStartup(false);
        bean.afterPropertiesSet();
        return (DataSource) bean.getObject();
    }
}
