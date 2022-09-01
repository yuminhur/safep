package com.dksys.shem.web.stnd.service;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;

import com.dksys.shem.exception.BizException;

@Service("SrvyMngService")
public class SrvyMngServiceImpl implements SrvyMngService
{
	private final Logger log = LogManager.getLogger(this.getClass());
			
	@Resource(name="sqlSessionTemplate")
	private SqlSessionTemplate dao;
	
	// 설문_관리 조회
	public List<Map<String, Object>> searchSrvyMngList(Map<String, Object> params) throws BizException
	{
		return dao.selectList("srvy.srvyMng.searchSrvyMngList", params);
	}
	
	// 설문_관리 조회 totalCount
	public int searchSrvyMngListTotalCount(Map<String, Object> params) throws BizException
	{	
		return dao.selectOne("srvy.srvyMng.searchSrvyMngListTotalCount", params);
	}
	
	// 설문_관리 조회 : 참조치 (직무스트레스)
	public List<Map<String, Object>> searchRefList() throws BizException
	{
		return dao.selectList("srvy.srvyMng.searchRefList");
	}
	
	// 설문_관리 조회 : 질문유형
	public List<Map<String, Object>> searchQustTypeGrpList() throws BizException
	{
		return dao.selectList("srvy.srvyMng.searchQustTypeGrpList");
	}
	
	// 설문_관리 저장 : 신규등록
	public void insertSrvyBase(Map<String, Object> params) throws BizException
	{
		int cnt = 0;
		
		cnt = dao.insert("srvy.srvyMng.insertSrvyBase", params);
		
		if(cnt == 0) {
			throw new BizException("ECOM999", new String[]{"설문 저장이 실패하였습니다."});
		}
		
	}
	
	// 설문_관리 저장 : 수정
	public void updateSrvyBase(Map<String, Object> params) throws BizException
	{
		int cnt = 0;		
		cnt = dao.update("srvy.srvyMng.updateSrvyBase", params);
		
		if(cnt == 0) {
			throw new BizException("ECOM999", new String[]{"설문 수정이 실패하였습니다."});
		}

	}
	
	// 설문_관리 팝업 조회
	public Map<String, Object> searchSrvyBase(Map<String, Object> params) throws BizException
	{		
		return dao.selectOne("srvy.srvyMng.searchSrvyBase", params);
	}
	
	// 설문_관리 저장 : 삭제
	public void deleteSrvyBase(Map<String, Object> params) throws BizException
	{
		int cnt = 0;		
		cnt = dao.update("srvy.srvyMng.deleteSrvyBase", params);
		
		if(cnt == 0) {
			throw new BizException("ECOM999", new String[]{"설문 삭제가 실패하였습니다."});
		}

	}
	
}
