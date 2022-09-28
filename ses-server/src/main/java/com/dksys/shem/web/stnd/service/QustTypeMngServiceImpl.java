package com.dksys.shem.web.stnd.service;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;

import com.dksys.shem.exception.BizException;

@Service("QustTypeMngService")
public class QustTypeMngServiceImpl implements QustTypeMngService
{
	private final Logger log = LogManager.getLogger(this.getClass());
			
	@Resource(name="sqlSessionTemplate")
	private SqlSessionTemplate dao;
	
	// 질문_유형_관리 조회 : srvyDivCd
	public List<Map<String, Object>> searchSrvyDivCdList() throws BizException
	{
		return dao.selectList("stnd.qustTypeMng.searchSrvyDivCdList");
	}
	
	// 질문_유형_관리 조회 : qustBase
	public List<Map<String, Object>> searchQustBaseList(Map<String, Object> params) throws BizException
	{
		return dao.selectList("stnd.qustTypeMng.searchQustBaseList", params);
	}
	
	// 질문_유형_관리 조회 : qustDetl
	public List<Map<String, Object>> searchQustDetlList(Map<String, Object> params) throws BizException
	{
		return dao.selectList("stnd.qustTypeMng.searchQustDetlList", params);
	}
	
	// 질문_유형_관리 저장 : qustBase
	public void saveQustBaseList(List<Map<String, Object>> params) throws BizException
	{
		for(int i = 0; i < params.size(); i++) {
			
			switch(String.valueOf(params.get(i).get("crud"))) {
				case "I":
					this.insertQustBaseList(params.get(i));
				break;
				case "U":
					this.updateQustBaseList(params.get(i));
				break;
				case "D":
					this.deleteQustBaseList(params.get(i));
				break;
			}
		}		
	}
	
	// 질문_유형_관리 저장 : qustBase insert
	public void insertQustBaseList(Map<String, Object> params) throws BizException
	{
		int cnt = 0;		
		cnt = dao.insert("stnd.qustTypeMng.insertQustBaseList", params);
		
		if(cnt == 0) {
			throw new BizException("ECOM999", new String[]{"질문 유형 저장이 실패하였습니다."});
		}
		
		dao.insert("stnd.qustTypeMng.insertQustDetlFix", params);
		
		if("JOB_STRS".equals(params.get("srvyDivCd"))) {
			dao.insert("stnd.qustTypeMng.insertQustDetlJobStrsFix", params);
		}
		
	}
	
	// 질문_유형_관리 저장 : qustBase update
	public void updateQustBaseList(Map<String, Object> params) throws BizException
	{
		int cnt = 0;		
		cnt = dao.update("stnd.qustTypeMng.updateQustBaseList", params);
		
		if(cnt == 0) {
			throw new BizException("ECOM999", new String[]{"질문 유형 수정이 실패하였습니다."});
		}
	}
	
	// 질문_유형_관리 저장 : qustBase delete
	public void deleteQustBaseList(Map<String, Object> params) throws BizException
	{
		int cnt = 0;		
		cnt = dao.update("stnd.qustTypeMng.deleteQustBaseList", params);
		
		if(cnt == 0) {
			throw new BizException("ECOM999", new String[]{"질문 유형 삭제가 실패하였습니다."});
		}
		
		dao.update("stnd.qustTypeMng.deleteQustDetlFix", params);
	}
	
	// 질문_유형_관리 저장 : qustDetl
	public void saveQustDetlList(List<Map<String, Object>> params) throws BizException
	{
		for(int i = 0; i < params.size(); i++) {
			
			switch(String.valueOf(params.get(i).get("crud"))) {
				case "I":
					this.insertQustDetlList(params.get(i));
				break;
				case "U":
					this.updateQustDetlList(params.get(i));
				break;
				case "D":
					this.deleteQustDetlList(params.get(i));
				break;
			}
		}		
	}
	
	// 질문_유형_관리 저장 : qustDetl insert
	public void insertQustDetlList(Map<String, Object> params) throws BizException
	{
		int cnt = 0;		
		cnt = dao.insert("stnd.qustTypeMng.insertQustDetlList", params);
		
		if(cnt == 0) {
			throw new BizException("ECOM999", new String[]{"질문 상세 저장이 실패하였습니다."});
		}
	}
	
	// 질문_유형_관리 저장 : qustDetl update
	public void updateQustDetlList(Map<String, Object> params) throws BizException
	{
		int cnt = 0;		
		cnt = dao.update("stnd.qustTypeMng.updateQustDetlList", params);
		
		if(cnt == 0) {
			throw new BizException("ECOM999", new String[]{"질문 상세 수정이 실패하였습니다."});
		}
	}
	
	// 질문_유형_관리 저장 : qustDetl delete
	public void deleteQustDetlList(Map<String, Object> params) throws BizException
	{
		int cnt = 0;		
		cnt = dao.update("stnd.qustTypeMng.deleteQustDetlList", params);
		
		if(cnt == 0) {
			throw new BizException("ECOM999", new String[]{"질문 상세 삭제가 실패하였습니다."});
		}
	}
	
}
