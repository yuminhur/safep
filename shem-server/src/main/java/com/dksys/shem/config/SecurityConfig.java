package com.dksys.shem.config;

import com.dksys.shem.auth.JwtTokenFilter;
import lombok.extern.log4j.Log4j2;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import java.util.LinkedHashSet;

@Log4j2
@Configuration
@EnableWebSecurity
public class SecurityConfig extends WebSecurityConfigurerAdapter {

    public static String[] AUTH_SKIP_URIS = new String[]{
            "/api/v1/**",
            "/V1/**",
            "/V1/searchFileTest.sm",
            "/V1/filesUpload.sm",
            "/V1/searchFile.sm",
            "/V1/deleteFiles.sm",
            "/common/v1/heartbeat",
            "/shem/login.sm",    // 로그인
    };

    @Autowired
    private JwtTokenFilter jwtTokenFilter;

    @Override
    protected void configure(HttpSecurity http) throws Exception {

//		http.csrf().disable()
//			.authorizeRequests()							// 요청 권한관리 시작점
//				.antMatchers(AUTH_SKIP_URIS).permitAll();	// 해당 URL은 공개

        log.info("jcw SecurityConfig configure AUTH_SKIP_URIS :: {} ", AUTH_SKIP_URIS);

        http.headers().frameOptions().disable()
                .and()
                .csrf().disable()
                .addFilterBefore(jwtTokenFilter, UsernamePasswordAuthenticationFilter.class)
                .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                .and()
                .authorizeRequests()
                .antMatchers(AUTH_SKIP_URIS).permitAll()
                .anyRequest().authenticated()
                .and()
                .logout()
                .invalidateHttpSession(true)
        ;

    }

    @Bean
    public LinkedHashSet<String> blackListToken() {
        return new LinkedHashSet<String>();
    }
}
