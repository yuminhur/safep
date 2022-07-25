package com.dksys.shem.api.service;

import com.dksys.shem.api.domain.AccountVO;
import com.dksys.shem.exception.BizException;

public interface AuthService
{
	AccountVO login(AccountVO params) throws BizException;
	
	void logout() throws BizException;
}
