package com.dongkuk.eim.web.stnd.service;

import java.util.List;
import java.util.Map;

import com.dongkuk.eim.exception.BizException;

public interface MenuMngService
{
	// 메뉴_관리 조회 : menuBase
	List<Map<String, Object>> searchMenuBaseList(Map<String, Object> params) throws BizException;
	
	// 메뉴_관리 중복 체크 : menuBase
	int chkDupSaveBase(Map<String, Object> params) throws BizException;

	// 메뉴_관리 저장 : menuBase
	void saveMenuBaseList(List<Map<String, Object>> params) throws BizException;
	
}
