package com.dksys.shem.config;

import java.util.LinkedHashSet;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.dksys.shem.auth.JwtTokenFilter;

@Configuration
@EnableFeignClients(basePackages = "com.dksys.shem.api.feign.client")
public class FeignConfig extends WebSecurityConfigurerAdapter
{
//	public static String[] AUTH_SKIP_URIS = new String[] {
//		"/common/v1/heartbeat",
//		"/ses/download/excel",	// 로그인
//	};
//	
//	@Autowired
//	private JwtTokenFilter jwtTokenFilter;
//	
//	@Override
//	protected void configure(HttpSecurity http) throws Exception
//	{
//		http.headers().frameOptions().disable()
//		.and()
//		.csrf().disable()
//		.addFilterBefore(jwtTokenFilter, UsernamePasswordAuthenticationFilter.class)
//		.sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS)
//		.and()
//		.authorizeRequests()
//			.antMatchers(AUTH_SKIP_URIS).permitAll()
//			.anyRequest().authenticated()
//		.and()
//		.logout()
//			.invalidateHttpSession(true)
//		;
//	}
//	
//    @Bean
//    public LinkedHashSet<String> blackListToken() {
//    	return new LinkedHashSet<String>();
//    }
}
