package com.dksys.shem.api.controller;


import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dksys.shem.api.domain.AccountVO;
import com.dksys.shem.api.domain.RtnMsg;
import com.dksys.shem.api.service.AuthService;
import com.dksys.shem.exception.BizException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

//@Slf4j
@RestController
@RequestMapping("/shem/")
public class AuthController
{
	@Autowired
	private AuthService authService;
	
	private final Logger log = LogManager.getLogger(this.getClass());
	
	@RequestMapping("/login.sh")
	public RtnMsg login(@RequestBody AccountVO params) throws BizException
	{
		log.info("login process log");
		System.out.println("login process sysout");
		
		AccountVO userInfo = authService.login(params);
		
		List<Map<String, String>> menuAuthList = authService.searchMenuAuthList(params);
		
		List<Map<String, String>> srvyTrgtList = authService.searchSrvyTrgtList(params);
		
		Map<String, Object> result = new HashMap<String, Object>();
		result.put("userInfo"    , userInfo);
		result.put("menuAuthList", menuAuthList);
		result.put("srvyTrgtList", srvyTrgtList);
		
		RtnMsg vo = new RtnMsg();
		vo.setRtnData(result);

		return vo;
	}
	
	@RequestMapping("/logout.sh")
	public RtnMsg logout() throws BizException
	{
		log.info("logout process log");
		System.out.println("logout process sysout");
		
		authService.logout();
		
		RtnMsg vo = new RtnMsg();
		vo.setRtnData("OK");
		return vo;
	}
}
