package com.dksys.shem.config;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

//@Configuration
//@EnableFeignClients(basePackages = "com.dksys.shem.api.feign.client")
//@ComponentScan(basePackages = "com.dksys.shem.api.feign.client")
public class FeignConfig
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
