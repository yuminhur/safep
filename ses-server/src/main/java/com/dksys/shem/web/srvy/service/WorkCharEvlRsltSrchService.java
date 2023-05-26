package com.dksys.shem.web.srvy.service;

import java.util.List;
import java.util.Map;

import com.dksys.shem.exception.BizException;

public interface WorkCharEvlRsltSrchService
{
	// 근로자_특성_평가_결과 조회
	List<Map<String, Object>> searchWorkCharEvlRslt(Map<String, Object> params) throws BizException;
	
	// 근로자_특성_평가_결과 조회 totalCount
	int searchWorkCharEvlRsltTotalCount(Map<String, Object> params) throws BizException;
	
	// 근로자_특성_평가_결과 조건 리스트 조회 :: 설문명
	List<Map<String, Object>> searchSrvyNmList(Map<String, Object> params) throws BizException;
	
	// 근로자_특성_평가_결과 조건 리스트 조회 :: 시행연도
	List<Map<String, Object>> searchSrvyEnfcYyList(Map<String, Object> params) throws BizException;
	
	// 근로자_특성_평가_결과 재평가
	void saveSrvyRetry(Map<String, Object> params) throws BizException;
	
	// jcw test logic :: 근로자_특성_평가_결과 저장
	void saveWorkCharEvlRslt(String srvyNo, String srvyRd, String trgtUserId, String sexCd, String comOrgId) throws BizException;
}
