package com.dksys.shem.auth;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Enumeration;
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
		
		log.info("jcw doFilter  request.getContentType :: {} ", request.getContentType());
		log.info("jcw doFilter  response :: {} ", response);
		log.info("jcw doFilter  chain :: {} ", chain);
		
		Enumeration enu = servletRequest.getAttributeNames();
		while( enu.hasMoreElements() ) {
			log.info("jcw doFilter  servletRequest :: {} ", servletRequest.getAttribute((String)enu.nextElement()));			
		}
		
		Enumeration enu1 = servletRequest.getParameterNames();
		while( enu1.hasMoreElements() ) {
			log.info("jcw doFilter  servletRequest :: {} ", servletRequest.getParameter((String)enu1.nextElement()));			
		}
		
		log.info("jcw doFilter  servletResponse :: {} ", servletResponse);
		
		String uri = servletRequest.getRequestURI();
		
		boolean isSkipAuth = false;
		if ( GEUtil.antmachers(uri, SecurityConfig.AUTH_SKIP_URIS) )
		{
			isSkipAuth = true;
		}
		
		String token = this.jwtTokenProvider.getRequestToken(servletRequest);
		log.debug("token filter : {} / {} / {}", isSkipAuth, uri, token);
		
		if ( token == null )
		{
			chain.doFilter(request, response);
			return;
		}
		else
		{
			// 토큰 검증실패
			if ( this.jwtTokenProvider.validateToken(token) == false )
			{
				if ( isSkipAuth == true )
				{
					chain.doFilter(request, response);
					return;
				}
				
				servletResponse.setStatus(HttpStatus.FORBIDDEN.value());
			}
			else
			{
				DecodedJWT jwt = this.jwtTokenProvider.decodeToken(token);
			
				String userId   = jwt.getClaim("userId"  ).asString();
				String clientId = jwt.getClaim("clientId").asString();
//				String comOrgId = jwt.getClaim("comOrgId").asString();
//				String orgId    = jwt.getClaim("orgId"   ).asString();
//				String userId   = jwt.getClaim("userId"  ).asString();
//				String empNo    = jwt.getClaim("empNo"   ).asString();
//				String empNm    = jwt.getClaim("empNm"   ).asString();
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
				return;
			}
		}
	}
}
