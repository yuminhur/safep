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
	@Bean(name="hikariConfig")
	@Primary
	@ConfigurationProperties(prefix="spring.datasource.hikari")
	public HikariConfig hikariConfig()
	{
		HikariConfig config = new HikariConfig();
		return config;
	}
	
	@Bean(name="dataSource")
	@Primary
	public DataSource dataSource() throws Exception
	{
		return new HikariDataSource(hikariConfig());
	}
}
