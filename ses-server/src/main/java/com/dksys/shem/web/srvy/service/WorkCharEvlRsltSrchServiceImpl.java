package com.dksys.shem.web.srvy.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dksys.shem.exception.BizException;
import com.dksys.shem.web.cmon.service.WorkCharEvlAnalService;

import lombok.extern.slf4j.Slf4j;

@Service("WorkCharEvlRsltSrchService")
public class WorkCharEvlRsltSrchServiceImpl implements WorkCharEvlRsltSrchService
{
	private final Logger log = LogManager.getLogger(this.getClass());
	
	@Autowired
	private WorkCharEvlAnalService workCharEvlAnalSerivce;
		
	@Resource(name="sqlSessionTemplate")
	private SqlSessionTemplate dao;
	
	// 근로자_특성_평가_결과 조회
	public List<Map<String, Object>> searchWorkCharEvlRslt(Map<String, Object> params) throws BizException
	{
		
//		if (((String)params.get("srvyNo")).isEmpty() || ((String)params.get("srvyRd")).isEmpty() || ((String)params.get("trgtUserId")).isEmpty()) {
//			throw new BizException("ECOM999", new String[]{"설문번호, 설문회차, 사용자id 중 필수 값이 누락되었습니다."});
//		}
		
//		Map<String, Object> params = new HashMap<String, Object>();
		
//		params.put("srvyNo", srvyNo);
//		params.put("srvyRd", srvyRd);
//		params.put("trgtUserId", trgtUserId);
		return dao.selectList("srvy.workCharEvlRsltSrch.searchWorkCharEvlRslt", params);
	}
	
	// 근로자_특성_평가_결과 조건 리스트 조회 :: 설문명
	public List<Map<String, Object>> searchSrvyNmList() throws BizException
	{
		
		return dao.selectList("srvy.workCharEvlRsltSrch.searchSrvyNmList");
	}
	
	// 근로자_특성_평가_결과 조건 리스트 조회 :: 시행연도
	public List<Map<String, Object>> searchSrvyEnfcYyList() throws BizException
	{
		return dao.selectList("srvy.workCharEvlRsltSrch.searchSrvyEnfcYyList");
	}
	
	// jcw test logic :: 근로자_특성_평가_결과 저장
	public void saveWorkCharEvlRslt (String srvyNo, String srvyRd, String trgtUserId) throws BizException
	{
		
		workCharEvlAnalSerivce.saveWorkCharEvlRsltTdo(srvyNo, srvyRd, trgtUserId);
		
	}
	
	public int searchWorkCharEvlRsltTotalCount(Map<String, Object> params) 
	{
		
		return dao.selectOne("srvy.workCharEvlRsltSrch.searchWorkCharEvlRsltTotalCount", params);
		
	}
	
	// 결과 분석표 조회
	public Map<String, Object> searchRsltAnal () 
	{
		
		return null;
	}
	
	private List<Map<String, Object>> searchQustAnsr(Map<String, Object> params)
	{
		return dao.selectList("srvy.workCharEvlRsltSrch.searchTest", params);
	}
}
