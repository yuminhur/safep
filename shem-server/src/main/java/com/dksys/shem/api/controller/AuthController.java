package com.dksys.shem.api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dksys.shem.api.domain.AccountVO;
import com.dksys.shem.api.domain.RtnMsg;
import com.dksys.shem.api.service.AuthService;
import com.dksys.shem.exception.BizException;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/shem/")
public class AuthController
{
	@Autowired
	private AuthService authService;
	
	@RequestMapping("/login")
	public RtnMsg login(@RequestBody AccountVO params) throws BizException
	{
		AccountVO userInfo = authService.login(params);
		
		RtnMsg vo = new RtnMsg();
		vo.setRtnData(userInfo);

		return vo;
	}
	
	@RequestMapping("/logout")
	public RtnMsg logout() throws BizException
	{
		authService.logout();
		
		RtnMsg vo = new RtnMsg();
		vo.setRtnData("OK");
		return vo;
	}
}
