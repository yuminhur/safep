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
	
	// 보기_유형_관리 저장 : examBase insert
	public void saveExamBaseList(List<Map<String, Object>> params) throws BizException
	{
		for(int i = 0; i < params.size(); i++) {
			
			switch(String.valueOf(params.get(i).get("crud"))) {
				case "I":
					this.insertExamBaseList(params.get(i));
				break;
				case "U":
					this.updateExamBaseList(params.get(i));
				break;
				case "D":
					this.deleteExamBaseList(params.get(i));
				break;
			}
		}
	}
	
	// 보기_유형_관리 저장 : examBase insert
	public void insertExamBaseList(Map<String, Object> params) throws BizException
	{
		int cnt = 0;		
		cnt = dao.insert("stnd.examTypeMng.insertExamBaseList", params);
		
		if(cnt == 0) {
			throw new BizException("ECOM999", new String[]{"보기 유형 저장이 실패하였습니다."});
		}
	}
	
	// 보기_유형_관리 저장 : examBase update
	public void updateExamBaseList(Map<String, Object> params) throws BizException
	{
		int cnt = 0;		
		cnt = dao.update("stnd.examTypeMng.updateExamBaseList", params);
		
		if(cnt == 0) {
			throw new BizException("ECOM999", new String[]{"보기 유형 수정이 실패하였습니다."});
		}
	}
	
	// 보기_유형_관리 저장 : examBase delete
	public void deleteExamBaseList(Map<String, Object> params) throws BizException
	{
		int cnt = 0;		
		cnt = dao.update("stnd.examTypeMng.deleteExamBaseList", params);
		
		if(cnt == 0) {
			throw new BizException("ECOM999", new String[]{"보기 유형 삭제가 실패하였습니다."});
		}
	}
	
	// 보기_유형_관리 저장 : examDetl
	public void saveExamDetlList(List<Map<String, Object>> params) throws BizException
	{
		for(int i = 0; i < params.size(); i++) {
			
			switch(String.valueOf(params.get(i).get("crud"))) {
				case "I":
					this.insertExamDetlList(params.get(i));
				break;
				case "U":
					this.updateExamDetlList(params.get(i));
				break;
				case "D":
					this.deleteExamDetlList(params.get(i));
				break;
			}
		}
	}
	
	// 보기_유형_관리 저장 : examDetl insert
	public void insertExamDetlList(Map<String, Object> params) throws BizException
	{
		int cnt = 0;		
		cnt = dao.insert("stnd.examTypeMng.insertExamDetlList", params);
		
		if(cnt == 0) {
			throw new BizException("ECOM999", new String[]{"보기 상세 저장이 실패하였습니다."});
		}
	}
	
	// 보기_유형_관리 저장 : examDetl update
	public void updateExamDetlList(Map<String, Object> params) throws BizException
	{
		int cnt = 0;		
		cnt = dao.update("stnd.examTypeMng.updateExamDetlList", params);
		
		if(cnt == 0) {
			throw new BizException("ECOM999", new String[]{"보기 상세 수정이 실패하였습니다."});
		}
	}
	
	// 보기_유형_관리 저장 : examDetl delete
	public void deleteExamDetlList(Map<String, Object> params) throws BizException
	{
		int cnt = 0;		
		cnt = dao.update("stnd.examTypeMng.deleteExamDetlList", params);
		
		if(cnt == 0) {
			throw new BizException("ECOM999", new String[]{"보기 상세 삭제가 실패하였습니다."});
		}
	}
	
}
