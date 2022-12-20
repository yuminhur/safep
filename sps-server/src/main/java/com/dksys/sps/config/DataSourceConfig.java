package com.dksys.sps.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import javax.sql.DataSource;

@Configuration
@Profile("local")
public class DataSourceConfig {

    @Bean(name = "safetyHikariConfig")
    @ConfigurationProperties(prefix = "spring.datasource.hikari.safety")
    public HikariConfig safetyHikariConfig() {
        HikariConfig config = new HikariConfig();
        return config;
    }

    @Bean(name = "safetyDataSource")
    public DataSource safetyDataSource() throws Exception {
        return new HikariDataSource(safetyHikariConfig());
    }

    @Bean(name = "mainHikariConfig")
    @ConfigurationProperties(prefix = "spring.datasource.hikari.main")
    public HikariConfig mainHikariConfig() {
        HikariConfig config = new HikariConfig();
        return config;
    }

    @Bean(name = "mainDataSource")
    public DataSource mainDataSource() throws Exception {
        return new HikariDataSource(mainHikariConfig());
    }
    
}
