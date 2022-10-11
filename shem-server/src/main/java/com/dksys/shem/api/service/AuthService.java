package com.dksys.shem.api.service;

import java.util.List;
import java.util.Map;

import com.dksys.shem.api.domain.AccountVO;
import com.dksys.shem.exception.BizException;

public interface AuthService
{
	AccountVO login(AccountVO params) throws BizException;
	
	List<Map<String, String>> searchMenuAuthList(AccountVO params);
	
	List<Map<String, String>> searchSrvyTrgtList(AccountVO params);
	
	void logout() throws BizException;
}
