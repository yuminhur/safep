package com.dksys.shem.web.cmon.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dksys.shem.api.domain.RtnMsg;
import com.dksys.shem.exception.BizException;
import com.dksys.shem.web.cmon.service.AccountService;
import com.dksys.shem.web.cmon.vo.AccountVO;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/ses/cmon/")
public class AccountController
{
	@Autowired
	private AccountService accountService;
	
	@RequestMapping("/login")
	public RtnMsg login(@RequestBody AccountVO params) throws BizException
	{
		AccountVO userInfo = accountService.login(params);
		
		RtnMsg vo = new RtnMsg();
		vo.setRtnData(userInfo);

		return vo;
	}
	
	@RequestMapping("/logout")
	public RtnMsg logout() throws BizException
	{
		accountService.logout();
		
		RtnMsg vo = new RtnMsg();
		vo.setRtnData("OK");
		return vo;
	}
}
