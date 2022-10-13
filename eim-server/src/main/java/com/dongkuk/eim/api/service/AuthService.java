package com.dongkuk.eim.api.service;

import java.util.List;
import java.util.Map;

import com.dongkuk.eim.exception.BizException;
import com.dongkuk.eim.api.domain.AccountVO;

public interface AuthService
{
	AccountVO login(AccountVO params) throws BizException;
	
	List<Map<String, String>> searchMenuAuthList(AccountVO params);
	
	void logout() throws BizException;
}
