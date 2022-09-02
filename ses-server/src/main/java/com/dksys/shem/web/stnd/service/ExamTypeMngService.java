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
	
}
