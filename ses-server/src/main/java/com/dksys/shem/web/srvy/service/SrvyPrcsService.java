package com.dksys.shem.web.srvy.service;

import java.util.List;
import java.util.Map;

import com.dksys.shem.exception.BizException;

public interface SrvyPrcsService
{
	//질문 조회
	List<Map<String,Object>> searchQustList(Map<String, Object> params) throws BizException;
	
	//답 저장
	public void saveEvlRslt(Map<String, Object> params) throws BizException;
}
