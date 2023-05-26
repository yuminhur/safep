package com.dksys.shem.web.srvy.service;

import java.util.List;
import java.util.Map;

import com.dksys.shem.exception.BizException;

public interface JobStrsEvlRsltSrchService
{
	// 직무_스트레스_평가_결과 조회
	List<Map<String, Object>> searchJobStrsEvlRslt(Map<String, Object> params) throws BizException;
	
	// 직무_스트레스_평가_결과 조회 totalCount
	int searchJobStrsEvlRsltTotalCount(Map<String, Object> params) throws BizException;
	
	// 직무_스트레스_평가_결과 조건 리스트 조회 :: 설문명
	List<Map<String, Object>> searchSrvyNmList(Map<String, Object> params) throws BizException;
	
	// 직무_스트레스_평가_결과 조건 리스트 조회 :: 시행연도
	List<Map<String, Object>> searchSrvyEnfcYyList(Map<String, Object> params) throws BizException;
	
	// 직무_스트레스_평가_결과 재평가
	void saveSrvyRetry(Map<String, Object> params) throws BizException;
	
	// jcw test logic :: 직무_스트레스_평가_결과 저장
	void saveJobStrsEvlRslt(String srvyNo, String srvyRd, String trgtUserId, String sexCd, String comOrgId) throws BizException;
	
	// jcw test logic :: 직무_스트레스_평가_결과 저자용 데이터 조회
	Map<String, Object> searchJobStrsEvlRsltTdo(String srvyNo, String srvyRd, String trgtUserId, String sexCd) throws BizException;
}
