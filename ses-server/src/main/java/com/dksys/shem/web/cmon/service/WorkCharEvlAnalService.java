package com.dksys.shem.web.cmon.service;

import java.util.Map;

import com.dksys.shem.exception.BizException;

public interface WorkCharEvlAnalService
{
	Map<String, Object> getSmlAvgIdx(String srvyNo, String srvyRd, String trgtUserId);
	
	// 근로자_특성_평가_결과 조회
	Map<String, Object> getWorkCharEvlRsltTdo(String srvyNo, String srvyRd, String trgtUserId, String sexCd);
	
	// 근로자_특성_평가_결과 저장
	void saveWorkCharEvlRsltTdo(String srvyNo, String srvyRd, String trgtUserId, String sexCd, String comOrgId) throws BizException;
}
