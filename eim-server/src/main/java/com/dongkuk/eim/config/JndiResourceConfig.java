package com.dongkuk.eim.config;

import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.jndi.JndiObjectFactoryBean;

import javax.naming.NamingException;
import javax.sql.DataSource;

@Log4j2
@Configuration
@Profile("!local")
public class JndiResourceConfig {

    @Value("${spring.datasource.eim.jndi-name:SHEM_EIM}")
    private String eimJndiName;

    @Value("${spring.datasource.main.jndi-name:SHEM_MAIN}")
    private String mainJndiName;

    @Value("${spring.datasource.secondary.jndi-name:INSA}")
    private String insaJndiName;

    @Bean(name = "eimDataSource")
    public DataSource eimDataSource() throws IllegalArgumentException, NamingException {
        JndiObjectFactoryBean bean = new JndiObjectFactoryBean();
        bean.setJndiName(eimJndiName);
        bean.setProxyInterface(DataSource.class);
        bean.setLookupOnStartup(false);
        bean.afterPropertiesSet();
        return (DataSource) bean.getObject();
    }

    @Bean(name = "mainDataSource")
    public DataSource mainDataSource() throws IllegalArgumentException, NamingException {
        JndiObjectFactoryBean bean = new JndiObjectFactoryBean();
        bean.setJndiName(mainJndiName);
        bean.setProxyInterface(DataSource.class);
        bean.setLookupOnStartup(false);
        bean.afterPropertiesSet();
        return (DataSource) bean.getObject();
    }

    @Bean(name = "insaDataSource")
    public DataSource insaDataSource() throws IllegalArgumentException, NamingException {
        JndiObjectFactoryBean bean = new JndiObjectFactoryBean();    // create JNDI data source
        bean.setJndiName(insaJndiName);                                // jndiDataSource is name of JNDI data source
        bean.setProxyInterface(DataSource.class);
        bean.setLookupOnStartup(false);
        bean.afterPropertiesSet();
        return (DataSource) bean.getObject();
    }

}
