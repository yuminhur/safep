package com.dksys.shem.auth;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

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
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;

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
		log.info("jcw doFilter  request.getContentLength :: {} ", request.getContentLength());
		log.info("jcw doFilter  response :: {} ", response);
		log.info("jcw doFilter  chain :: {} ", chain);
		
		Enumeration enu = servletRequest.getAttributeNames();
		while( enu.hasMoreElements() ) {
			String key = (String)enu.nextElement();
			log.info("jcw doFilter  attribute :: {}/{} ", key,servletRequest.getAttribute(key));			
		}
		
		Enumeration enu1 = servletRequest.getParameterNames();
		while( enu1.hasMoreElements() ) {
			String key = (String)enu1.nextElement();
			log.info("jcw doFilter  parameter:: {}/{} ", key,servletRequest.getParameter(key));			
		}
		
		if ( "multipart/form-data".equals(servletRequest.getContentType()) ) {
			Collection<Part> parts = servletRequest.getParts();
			log.info("size {}",parts.size());
			
			for ( Part part : parts )
			{
				log.info("name/size:{}/{}", part.getName(), part.getSize());
			}			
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
