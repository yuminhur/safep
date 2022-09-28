package com.dksys.shem.web.stnd.service;

import java.util.List;
import java.util.Map;

import com.dksys.shem.exception.BizException;

public interface ExamTypeMngService
{
	// 보기_유형_관리 조회 : examBase
	List<Map<String, Object>> searchExamBaseList(Map<String, Object> params) throws BizException;
	
	// 보기_유형_관리 조회 : examDetl
	List<Map<String, Object>> searchExamDetlList(Map<String, Object> params) throws BizException;
	
	// 보기_유형_관리 저장 : examBase
	void saveExamBaseList(List<Map<String, Object>> params) throws BizException;	
	
//	// 보기_유형_관리 저장 : examBase insert
//	void insertExamBaseList(Map<String, Object> params) throws BizException;
//	
//	// 보기_유형_관리 저장 : examBase update
//	void updateExamBaseList(Map<String, Object> params) throws BizException;
//	
//	// 보기_유형_관리 저장 : examBase delete
//	void deleteExamBaseList(Map<String, Object> params) throws BizException;
	
	// 보기_유형_관리 저장 : examDetl
	void saveExamDetlList(List<Map<String, Object>> params) throws BizException;

//	// 보기_유형_관리 저장 : examDetl insert
//	void insertExamDetlList(Map<String, Object> params) throws BizException;
//	
//	// 보기_유형_관리 저장 : examDetl update
//	void updateExamDetlList(Map<String, Object> params) throws BizException;
//	
//	// 보기_유형_관리 저장 : examDetl delete
//	void deleteExamDetlList(Map<String, Object> params) throws BizException;
	
}
