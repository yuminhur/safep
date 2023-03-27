package com.dksys.shem.web.stnd.service;

import java.util.List;
import java.util.Map;

import com.dksys.shem.exception.BizException;

public interface SrvyMngService
{
	// 설문_관리 조건 조회 : 시행년도
	List<Map<String, Object>> searchSrvyEnfcYyList() throws BizException;
	
	// 설문_관리 조회
	List<Map<String, Object>> searchSrvyMngList(Map<String, Object> params) throws BizException;
	
	// 설문_관리 조회 totalCount
	int searchSrvyMngListTotalCount(Map<String, Object> params) throws BizException;
		
	// 설문_관리 조회 : 참조치 (직무스트레스)
	List<Map<String, Object>> searchRefList(Map<String, Object> params) throws BizException;
		
	// 설문_관리 조회 : 질문유형
	List<Map<String, Object>> searchQustTypeGrpList(Map<String, Object> params) throws BizException;
	
	// 설문_관리 저장 : 신규등록
	void insertSrvyBase(Map<String, Object> params) throws BizException;
	
	// 설문_관리 저장 : 수정
	void updateSrvyBase(Map<String, Object> params) throws BizException;
	
	// 설문_관리 팝업 조회
	Map<String, Object> searchSrvyBase(Map<String, Object> params) throws BizException;
	
	// 설문_관리 저장 : 삭제
	void deleteSrvyBase(Map<String, Object> params) throws BizException;	
	
}
