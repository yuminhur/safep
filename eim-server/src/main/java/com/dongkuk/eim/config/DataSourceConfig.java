package com.dongkuk.eim.config;

import javax.sql.DataSource;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

@Configuration
@Profile("local")
public class DataSourceConfig {

    @Bean(name = "eimHikariConfig")
    @ConfigurationProperties(prefix = "spring.datasource.hikari.eim")
    public HikariConfig eimHikariConfig() {
        HikariConfig config = new HikariConfig();
        return config;
    }

    @Bean(name = "eimDataSource")
    public DataSource eimDataSource() throws Exception {
        return new HikariDataSource(eimHikariConfig());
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

    @Bean(name = "insaHikariConfig")
    @ConfigurationProperties(prefix = "spring.datasource.hikari.secondary")
    public HikariConfig insaHikariConfig() {
        HikariConfig config = new HikariConfig();
        return config;
    }

    @Bean(name = "insaDataSource")
    public DataSource insaDataSource() throws Exception {
        return new HikariDataSource(insaHikariConfig());
    }

}
