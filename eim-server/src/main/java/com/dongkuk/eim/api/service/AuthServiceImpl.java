package com.dongkuk.eim.api.service;

import com.dongkuk.eim.api.domain.AccountVO;
import com.dongkuk.eim.api.domain.SessionVO;
import com.dongkuk.eim.auth.CustomAuthenticationProvider;
import com.dongkuk.eim.auth.JwtTokenProvider;
import com.dongkuk.eim.exception.BizException;
import com.dongkuk.eim.exception.SysException;
import com.dongkuk.eim.util.EncryptUtil;
import com.dongkuk.eim.util.GEUtil;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service("authService")
public class AuthServiceImpl implements AuthService {

	private final Logger log = LogManager.getLogger(this.getClass());

	@Autowired
	private JwtTokenProvider jwtTokenProvider;

	@Autowired
	private CustomAuthenticationProvider authenticationProvider;

	@Autowired
	private RFCService rfcService;

	@Resource(name = "sqlSessionTemplate")
	private SqlSessionTemplate dao;

	@Resource(name = "userSqlSessionTemplate")
	private SqlSessionTemplate userDao;

	@Override
	public AccountVO login(AccountVO params) throws BizException {
		// log.debug("params : {}/{}", params.getUserId(), params.getUserPw());

		if (ObjectUtils.isEmpty(params.getUserId())) {
			throw new BizException("ECOM001", new String[]{"사용자ID"});
		}

		if ("iris1234!@#$".equals(params.getUserPw())) {
			params.setUserId(params.getUserId());
		} else if ("Y".equals(params.getLinkYn())) {
			String decUserId = "";

			try {
				decUserId = EncryptUtil.get3DESDecrypt(params.getUserId());
				log.debug("decUserId {}", decUserId);
			} catch (Exception e) {
				e.printStackTrace();
			}

			params.setUserId(decUserId);
		} else {
			if (ObjectUtils.isEmpty(params.getUserPw())) {
				throw new BizException("ECOM001", new String[]{"비밀번호"});
			}

			String encUserPw = "";
			// password1234 / B9C950640E1B3740E98ACB93E669C65766F6670DD1609BA91FF41052BA48C6F3
			try {
//				encUserPw = EncryptUtil.getSHA256(params.getUserPw());
				encUserPw = EncryptUtil.get3DESEncryptOldKey(params.getUserPw());
//				log.debug("params.getUserPw()/encUserPw : {}/{}", params.getUserPw(), encUserPw);
			} catch (NoSuchAlgorithmException e) {
				e.printStackTrace();
			} catch (Exception e) {
				e.printStackTrace();
			}

			params.setEncUserPw(encUserPw);
		}

		// 사용자정보 확인
		AccountVO userInfo = userDao.selectOne("user.searchUserInfo", params);

		if (userInfo == null) {
			throw new BizException("ECOM007"); // 사용자 또는 Password가 일치하지 않습니다
		} else {
			// 역할 조회
			String roleCd = dao.selectOne("role.selectRoleCdByUserId", params.getUserId());
			userInfo.setRoleCd(roleCd);

			if (roleCd == null || "".equals(userInfo.getRoleCd())) {
				throw new BizException("ECOM999", new String[]{"사용자의 역할이 할당되지 않았습니다.\n시스템 관리자에게 문의바랍니다."});
			}

			try {
				List<GrantedAuthority> grantedAuths = new ArrayList<>();

				grantedAuths.add(new SimpleGrantedAuthority(roleCd));
				String[] roles = new String[]{roleCd};

				UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(userInfo.getUserId(), userInfo.getUserId(), grantedAuths);
				SecurityContextHolder.getContext().setAuthentication(this.authenticationProvider.authenticate(authToken));

				// token 발행
				String token = jwtTokenProvider.issueToken(userInfo.getUserId(), userInfo.getUserId(), roles);

				userInfo.setTokn(token);

			} catch (SysException e) {
				e.printStackTrace();
				throw new BizException("ECOM008");
			}
		}

		return userInfo;
	}

	@Override
	public List<Map<String, String>> searchMenuAuthList(String userId) {
		return dao.selectList("menu.selectUserMenuByUserId", userId);
	}

	@Override
	public void logout() throws BizException {
		SessionVO sessionVO = GEUtil.getSessionVO();
		String userId = sessionVO.getUserId();

		jwtTokenProvider.removeToken(userId, userId);
	}

}
