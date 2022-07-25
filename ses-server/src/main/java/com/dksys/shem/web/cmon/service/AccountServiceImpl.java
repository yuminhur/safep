package com.dksys.shem.web.cmon.service;

import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.dksys.shem.api.domain.SessionVO;
import com.dksys.shem.auth.CustomAuthenticationProvider;
import com.dksys.shem.auth.JwtTokenProvider;
import com.dksys.shem.exception.BizException;
import com.dksys.shem.exception.SysException;
import com.dksys.shem.util.EncryptUtil;
import com.dksys.shem.util.GEUtil;
import com.dksys.shem.util.XUtil;
import com.dksys.shem.web.cmon.vo.AccountVO;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service("accountService")
public class AccountServiceImpl implements AccountService
{
	@Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Autowired
    private CustomAuthenticationProvider authenticationProvider;
	
	@Resource(name="sqlSessionTemplate")
	private SqlSessionTemplate dao;
	
	@Override
	public AccountVO login(AccountVO params) throws BizException
	{
		log.debug("params : {}/{}", params.getUserId(), params.getUserPw());
		
		if ( XUtil.isEmpty(params.getUserId()) ) {
			throw new BizException("ECOM001", new String[] {"사용자ID"});
		}
		
		if ( XUtil.isEmpty(params.getUserPw()) ) {
			throw new BizException("ECOM001", new String[] {"비밀번호"});
		}
		
		// 사용자정보 확인
		String encUserPw = ""; 
		// password1234 / B9C950640E1B3740E98ACB93E669C65766F6670DD1609BA91FF41052BA48C6F3
		try {
			encUserPw = EncryptUtil.getSHA256(params.getUserPw());
			log.debug("encUserPw : {}", encUserPw);
		} catch ( NoSuchAlgorithmException e ) {
			e.printStackTrace();
		}
		
		params.setEncUserPw(encUserPw);
		
        Map<String, Object> result = null;
		
		AccountVO userInfo = this.searchUserInfo(params);
		
		if ( userInfo == null )
        {
            throw new BizException("ECOM007"); // 사용자 또는 Password가 일치하지 않습니다
        }
        else
        {

        	try {
	            List<GrantedAuthority> grantedAuths = new ArrayList<>();
	            grantedAuths.add(new SimpleGrantedAuthority("ROLE_USER"));
	
	            String[] roles = new String[] {"ROLE_USER"};
	
	            UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(userInfo.getUserId(), userInfo.getUserId(), grantedAuths);
	            SecurityContextHolder.getContext().setAuthentication(this.authenticationProvider.authenticate(authToken));
	
	            // token 발행
	            String token = jwtTokenProvider.issueToken(userInfo.getUserId(), userInfo.getUserId(), roles);
	
	            userInfo.setTokn(token);
	            
        	} catch ( SysException e ) {
        		e.printStackTrace();
                throw new BizException("ECOM008");
            }
        }
		
		return userInfo;
	}
	
	public void logout() throws BizException
	{
		SessionVO sessionVO = GEUtil.getSessionVO();
		String userId = sessionVO.getUserId();
		
		jwtTokenProvider.removeToken(userId, userId);
	}
	
	private AccountVO searchUserInfo(AccountVO params)
	{
		return dao.selectOne("cmon.searchUserInfo", params);
	}
}
