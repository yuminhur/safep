package com.dksys.shem.web.stnd.service;

import java.util.List;
import java.util.Map;

import com.dksys.shem.exception.BizException;

public interface RsltSrchAuthMngService
{
    //결과 조회 권한 조회	
	List<Map<String, Object>> searchRsltSrchAuthBaseList(Map<String, Object> params) throws BizException;
	
	//결과조회권한 cnt 조회
	int searchRsltSrchAuthBaseTotalCount(Map<String, Object> params) throws BizException;

	//설문 명 조회
	List<Map<String, Object>> searchSrvyNm(Map<String, Object> params) throws BizException;
	
	//결과조회권한 상세 조회
	List<Map<String, Object>> searchRsltSrchAuthDetlList(Map<String, Object> params) throws BizException;
	
	//결과조회권한 상세 cnt 조회
	int searchRsltSrchAuthDetlTotalCount(Map<String, Object> params) throws BizException;
	
	//결과조회권한 삭제
	void deleteRsltSrchAuthData(Map<String, Object> params) throws BizException;

}
