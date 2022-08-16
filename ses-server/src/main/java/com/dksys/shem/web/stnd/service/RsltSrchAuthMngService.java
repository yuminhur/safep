package com.dksys.shem.web.stnd.service;

import java.util.List;
import java.util.Map;

import com.dksys.shem.exception.BizException;

public interface RsltSrchAuthMngService
{
    //결과 조회 권한 조회	
	List<Map<String, Object>> searchRsltSrchAuthList(Map<String, Object> params) throws BizException;
	
	//결과조회권한 cnt
	int searchRsltSrchAuthTotalCount(Map<String, Object> params) throws BizException;
}
