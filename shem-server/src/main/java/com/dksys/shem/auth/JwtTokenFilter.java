package com.dksys.shem.auth;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.GenericFilterBean;

import com.auth0.jwt.interfaces.DecodedJWT;
import com.dksys.shem.config.SecurityConfig;
import com.dksys.shem.util.GEUtil;

@Component
public class JwtTokenFilter extends GenericFilterBean
{
	private final Logger log = LogManager.getLogger(this.getClass());
	
	@Autowired
    private JwtTokenProvider jwtTokenProvider;
	
	@Autowired 
	private CustomAuthenticationProvider authenticationProvider;
	
	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException
	{
		HttpServletRequest  servletRequest  = (HttpServletRequest)  request;
		HttpServletResponse servletResponse = (HttpServletResponse) response;
		
		String uri = servletRequest.getRequestURI();
		log.info("jcw JwtTokenFilter doFilter AUTH_SKIP_URIS :: {} ", SecurityConfig.AUTH_SKIP_URIS);
		boolean isSkipAuth = false;
		if ( GEUtil.antmachers(uri, SecurityConfig.AUTH_SKIP_URIS) )
		{
			isSkipAuth = true;
		}
		
		String token = this.jwtTokenProvider.getRequestToken(servletRequest);
		log.debug("token filter : {} / {} / {}", isSkipAuth, uri, token);
		
		if ( token == null )
		{
			log.debug("token is null");
			chain.doFilter(request, response);
			return;
		}
		else
		{
			log.debug("token is not null:{}",token);
			// 토큰 검증실패
			if ( this.jwtTokenProvider.validateToken(token) == false )
			{
				log.info("jcw JwtTokenFilter doFilter validateToken 1 :: {} ", this.jwtTokenProvider.validateToken(token));
				if ( isSkipAuth == true )
				{
					log.info("jcw JwtTokenFilter doFilter validateToken 2 if");
//					log.debug("skip url:{}",isSkipAuth);
					chain.doFilter(request, response);
					return;
				}
				else
				{
					log.info("jcw JwtTokenFilter doFilter validateToken 3 else");
					servletResponse.setStatus(HttpStatus.FORBIDDEN.value());
				}
			}
			else
			{
				DecodedJWT jwt = this.jwtTokenProvider.decodeToken(token);
				log.info("jcw JwtTokenFilter doFilter validateToken else 11 :: {} ", this.jwtTokenProvider.validateToken(token));
				String userId   = jwt.getClaim("userId").asString();
				String clientId = jwt.getClaim("clientId").asString();
				String[] roles  = jwt.getClaim("roles").asArray(String.class);
				
				List<GrantedAuthority> grantedAuths = new ArrayList<>();
				
				if ( roles != null && roles.length > 0)
				{
					for (String role : roles)
					{
						grantedAuths.add(new SimpleGrantedAuthority(role));
					}
				}

				UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(userId, clientId, grantedAuths);
				SecurityContextHolder.getContext().setAuthentication(this.authenticationProvider.authenticate(authToken));
				
				chain.doFilter(request, response);
			}
		}
	}
}
