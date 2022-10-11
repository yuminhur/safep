package com.dongkuk.eim.web.stnd.service;

import java.util.List;
import java.util.Map;

import com.dongkuk.eim.exception.BizException;

public interface RoleMngService
{
	// 역할_관리 조회 : roleBase
	List<Map<String, Object>> searchRoleBaseList(Map<String, Object> params) throws BizException;
	
	// 역할_관리 중복 체크 : roleBase
	int chkDupSaveBase(Map<String, Object> params) throws BizException;

	// 역할_관리 저장 : roleBase
	void saveRoleBaseList(List<Map<String, Object>> params) throws BizException;
	
}
