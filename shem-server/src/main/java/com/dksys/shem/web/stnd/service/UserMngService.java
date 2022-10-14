package com.dksys.shem.web.stnd.service;

import java.util.List;
import java.util.Map;

import com.dksys.shem.exception.BizException;

public interface UserMngService
{
	//사용자목록 조회
	List<Map<String, Object>> searchUserList(Map<String, Object> params) throws BizException;
	
	//사용자목록 조회cnt
	int searchUserListTotalCount(Map<String, Object> params) throws BizException;
	
	//비밀번호초기화
	void savePwInit(Map<String, Object> params) throws BizException;
}
