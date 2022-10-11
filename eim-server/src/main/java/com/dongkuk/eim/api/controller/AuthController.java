package com.dongkuk.eim.api.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.dongkuk.eim.api.domain.AccountVO;
import com.dongkuk.eim.api.domain.RtnMsg;
import com.dongkuk.eim.exception.BizException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dongkuk.eim.api.service.AuthService;

@RestController
@RequestMapping("/shem")
public class AuthController
{
	@Autowired
	private AuthService authService;
	
	private final Logger log = LogManager.getLogger(this.getClass());
	
	@RequestMapping("/login.sm")
	public RtnMsg login(@RequestBody AccountVO params) throws BizException
	{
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
	
	@RequestMapping("/logout.sm")
	public RtnMsg logout() throws BizException
	{
		authService.logout();
		
		RtnMsg vo = new RtnMsg();
		vo.setRtnData("OK");
		return vo;
	}
}
