package com.dksys.shem.web.stnd.service;

import java.util.List;
import java.util.Map;

import com.dksys.shem.exception.BizException;

public interface SrvyMngService
{
	// 설문_관리 조회
	List<Map<String, Object>> searchSrvyMngList(Map<String, Object> params) throws BizException;
	
	// 설문_관리 조회 totalCount
	int searchSrvyMngListTotalCount(Map<String, Object> params) throws BizException;
	
	// 설문_관리 조회 : 시행연도
	List<Map<String, Object>> searchSrvyEnfcYyList() throws BizException;
	
}
