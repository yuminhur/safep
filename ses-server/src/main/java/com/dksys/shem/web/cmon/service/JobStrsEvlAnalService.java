package com.dksys.shem.web.cmon.service;

import java.util.List;
import java.util.Map;

import com.dksys.shem.exception.BizException;

public interface JobStrsEvlAnalService
{	
	// 직무_스트레스_평가_결과 조회
	Map<String, Object> searchJobStrsEvlRsltTdo(String srvyNo, String srvyRd, String trgtUserId, String sexCd);
	
	// 직무_스트레스_평가_결과 저장
	void saveJobStrsEvlRsltTdo(String srvyNo, String srvyRd, String trgtUserId, String sexCd, String comOrgId) throws BizException;
}
