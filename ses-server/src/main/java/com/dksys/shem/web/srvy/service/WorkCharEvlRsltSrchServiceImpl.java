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
	public List<Map<String, Object>> searchWorkCharEvlRslt(String srvyNo, String srvyRd, String trgtUserId) throws BizException
	{
		log.debug("params : {} / {} / {}", srvyNo, srvyRd, trgtUserId);
		
		if (srvyNo.isEmpty() || srvyRd.isEmpty() || trgtUserId.isEmpty()) {
			throw new BizException("ECOM999", new String[]{"설문번호, 설문회차, 사용자id 중 필수 값이 누락되었습니다."});
		}
		
		Map<String, Object> params = new HashMap<String, Object>();
		
		params.put("srvyNo", srvyNo);
		params.put("srvyRd", srvyRd);
		params.put("trgtUserId", trgtUserId);		
		
		return dao.selectList("srvy.workCharEvlRsltSrch.searchWorkCharEvlRslt", params);
	}
	
	
	// jcw test logic :: 근로자_특성_평가_결과 저장
	public void saveWorkCharEvlRslt (String srvyNo, String srvyRd, String trgtUserId) throws BizException {
		
		workCharEvlAnalSerivce.saveWorkCharEvlRsltTdo(srvyNo, srvyRd, trgtUserId);
		
	}
	
	// 결과 분석표 조회
	public Map<String, Object> searchRsltAnal () {
		
		return null;
	}
	
	private List<Map<String, Object>> searchQustAnsr(Map<String, Object> params)
	{
		return dao.selectList("srvy.workCharEvlRsltSrch.searchTest", params);
	}
}
