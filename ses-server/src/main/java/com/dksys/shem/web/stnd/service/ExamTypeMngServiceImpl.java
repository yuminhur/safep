package com.dksys.shem.web.stnd.service;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;

import com.dksys.shem.exception.BizException;

@Service("ExamTypeMngService")
public class ExamTypeMngServiceImpl implements ExamTypeMngService
{
	private final Logger log = LogManager.getLogger(this.getClass());
			
	@Resource(name="sqlSessionTemplate")
	private SqlSessionTemplate dao;
	
	// 보기_유형_관리 조회 : examBase
	public List<Map<String, Object>> searchExamBaseList(Map<String, Object> params) throws BizException
	{
		return dao.selectList("stnd.examTypeMng.searchExamBaseList", params);
	}
	
	// 보기_유형_관리 조회 : examDetl
	public List<Map<String, Object>> searchExamDetlList(Map<String, Object> params) throws BizException
	{
		return dao.selectList("stnd.examTypeMng.searchExamDetlList", params);
	}
	
}
