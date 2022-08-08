package com.dksys.shem.config;

import javax.sql.DataSource;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Configuration
@Profile("local")
public class DataSourceConfig
{
	@Bean(name="shemHikariConfig")
	@Primary
	@ConfigurationProperties(prefix="spring.datasource.hikari.primary")
	public HikariConfig shemHikariConfig()
	{
		HikariConfig config = new HikariConfig();
		return config;
	}
	
	@Bean(name="shemDataSource")
	@Primary
	public DataSource shemDataSource() throws Exception
	{
		return new HikariDataSource(shemHikariConfig());
	}
	
	@Bean(name="insaHikariConfig")
	@ConfigurationProperties(prefix="spring.datasource.hikari.secondary")
	public HikariConfig insaHikariConfig()
	{
		HikariConfig config = new HikariConfig();
		return config;
	}
	
	@Bean(name="insaDataSource")
	public DataSource insaDataSource() throws Exception
	{
		return new HikariDataSource(insaHikariConfig());
	}
}
