package com.dksys.shem.web.srvy.service;

import java.util.List;
import java.util.Map;

import com.dksys.shem.exception.BizException;

public interface WorkCharEvlRsltSrchService
{
	// 근로자_특성_평가_결과 조회
	List<Map<String, Object>> searchWorkCharEvlRslt(String srvyNo, String srvyRd, String trgtUserId) throws BizException;
	
	// jcw test logic :: 근로자_특성_평가_결과 저장
	void saveWorkCharEvlRslt(String srvyNo, String srvyRd, String trgtUserId) throws BizException;
}
