package com.dksys.shem.web.cmon.service;

import com.dksys.shem.exception.BizException;
import com.dksys.shem.web.cmon.vo.AccountVO;

public interface AccountService
{
	AccountVO login(AccountVO params) throws BizException;
	
	void logout() throws BizException;
}
