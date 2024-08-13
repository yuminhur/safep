package com.dongkuk.eim.config;

import java.util.LinkedHashSet;

import com.dongkuk.eim.auth.JwtTokenFilter;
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

@Configuration
@EnableWebSecurity
public class SecurityConfig extends WebSecurityConfigurerAdapter {
	private final Logger log = LogManager.getLogger(this.getClass());

	public static String[] AUTH_SKIP_URIS = new String[]{
			"/common/v1/heartbeat",
			"/login.eim",    // 로그인
			"/**/api/public/**/*", // 공개 api
			"/esg/saveUploadIndexData.eim", //결재 완료 시 api
	};

	@Autowired
	private JwtTokenFilter jwtTokenFilter;

	@Override
	protected void configure(HttpSecurity http) throws Exception {

//		http.csrf().disable()
//			.authorizeRequests()							// 요청 권한관리 시작점
//				.antMatchers(AUTH_SKIP_URIS).permitAll();	// 해당 URL은 공개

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
				.invalidateHttpSession(true);
	}

	@Bean
	public LinkedHashSet<String> blackListToken() {
		return new LinkedHashSet<String>();
	}
}
