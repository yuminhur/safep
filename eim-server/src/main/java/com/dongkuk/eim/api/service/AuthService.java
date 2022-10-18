package com.dongkuk.eim.api.service;

import java.util.List;
import java.util.Map;

import com.dongkuk.eim.exception.BizException;
import com.dongkuk.eim.api.domain.AccountVO;

public interface AuthService {

	public AccountVO login(AccountVO params) throws BizException;

	public List<Map<String, String>> searchMenuAuthList(String userId);

	public void logout() throws BizException;

}
