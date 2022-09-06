package com.dksys.shem.web.stnd.service;

import java.util.List;
import java.util.Map;

import com.dksys.shem.exception.BizException;

public interface SrvyTrgtMngService
{
    //설문대상 기본 조회	
	List<Map<String, Object>> searchSrvyTrgtBaseList(Map<String, Object> params) throws BizException;
	
	//설문대상 기본 cnt 조회
	int searchSrvyTrgtBaseTotalCount(Map<String, Object> params) throws BizException;

	//설문대상 상세 조회	
	List<Map<String, Object>> searchSrvyTrgtDetlList(Map<String, Object> params) throws BizException;

	//설문대상 상세 cnt 조회
	int searchSrvyTrgtDetlTotalCount(Map<String, Object> params) throws BizException;

	//설문대상 저장
	void saveSrvyTrgtData(Map<String, Object> params) throws BizException;

	//설문대상 삭제
	void deleteSrvyTrgtData(Map<String, Object> params) throws BizException;
	

}
