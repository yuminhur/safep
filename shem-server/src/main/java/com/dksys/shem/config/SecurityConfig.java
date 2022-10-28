package com.dksys.shem.config;

import java.util.LinkedHashSet;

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

import com.dksys.shem.auth.JwtTokenFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig extends WebSecurityConfigurerAdapter
{
	private final Logger log = LogManager.getLogger(this.getClass());
	
	public static String[] AUTH_SKIP_URIS = new String[] {
			"/V1/**",
			"/V1/searchFileTest.sm",
			"/V1/filesUpload.sm",
			"/V1/searchFile.sm",
			"/V1/deleteFiles.sm",
			"/testFeign.sm",
			"/testFeign2.sm",
			"/common/v1/heartbeat",
			"/shem/login.sm",	// 로그인
	};
	
	@Autowired
	private JwtTokenFilter jwtTokenFilter;
	
	@Override
	protected void configure(HttpSecurity http) throws Exception
	{
		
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
