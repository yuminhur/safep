package com.dongkuk.eim.auth;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;

import com.dongkuk.eim.api.domain.SessionVO;

@Component
public class CustomAuthenticationProvider implements AuthenticationProvider
{
	private final Logger log = LogManager.getLogger(this.getClass());
	
	@Override
	public Authentication authenticate(Authentication authentication)
	{
		String userId   = (String) authentication.getPrincipal();
		String clientId = (String) authentication.getCredentials();
		List<SimpleGrantedAuthority> roleList = (List<SimpleGrantedAuthority>) authentication.getAuthorities();
				
		log.debug("userId : {}", userId);
		log.debug("clientId : {}", clientId);
		log.debug("CustomAuthenticationProvider 권한 : " + roleList);
		
		SessionVO user = new SessionVO();
		user.setUserId(userId);
		user.setClntId(clientId);
		user.setRoleList(roleList);
		
		UsernamePasswordAuthenticationToken result = (UsernamePasswordAuthenticationToken) authentication;
		result.setDetails(user);
		
		return result;
	}
	
	@Override
	public boolean supports(Class<?> authentication)
	{
		return authentication.equals(UsernamePasswordAuthenticationToken.class);
	}
}
