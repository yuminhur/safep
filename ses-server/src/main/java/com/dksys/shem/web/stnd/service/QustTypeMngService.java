package com.dksys.shem.web.stnd.service;

import java.util.List;
import java.util.Map;

import com.dksys.shem.exception.BizException;

public interface QustTypeMngService
{
	// 질문_유형_관리 조회 : srvyDivCd
	List<Map<String, Object>> searchSrvyDivCdList() throws BizException;
	
	// 질문_유형_관리 조회 : qustBase
	List<Map<String, Object>> searchQustBaseList(Map<String, Object> params) throws BizException;
	
	// 질문_유형_관리 조회 : qustDetl
	List<Map<String, Object>> searchQustDetlList(Map<String, Object> params) throws BizException;
	
	// 질문_유형_관리 저장 : qustBase 
	void saveQustBaseList(List<Map<String, Object>> params) throws BizException;
		
//	// 질문_유형_관리 저장 : qustBase insert
//	void insertQustBaseList(Map<String, Object> params) throws BizException;
//	
//	// 질문_유형_관리 저장 : qustBase update
//	void updateQustBaseList(Map<String, Object> params) throws BizException;
//	
//	// 질문_유형_관리 저장 : qustBase delete
//	void deleteQustBaseList(Map<String, Object> params) throws BizException;

	// 질문_유형_관리 저장 : qustDetl insert
	void saveQustDetlList(List<Map<String, Object>> params) throws BizException;
		
//	// 질문_유형_관리 저장 : qustDetl insert
//	void insertQustDetlList(Map<String, Object> params) throws BizException;
//	
//	// 질문_유형_관리 저장 : qustDetl update
//	void updateQustDetlList(Map<String, Object> params) throws BizException;
//	
//	// 질문_유형_관리 저장 : qustDetl delete
//	void deleteQustDetlList(Map<String, Object> params) throws BizException;
	
}
