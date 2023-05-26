package com.dksys.shem.web.srvy.service;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dksys.shem.api.domain.SessionVO;
import com.dksys.shem.exception.BizException;
import com.dksys.shem.util.GEUtil;
import com.dksys.shem.web.cmon.service.WorkCharEvlAnalService;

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
	public List<Map<String, Object>> searchSrvyNmList(Map<String, Object> params) throws BizException
	{
		
		return dao.selectList("srvy.workCharEvlRsltSrch.searchSrvyNmList", params);
	}
	
	// 근로자_특성_평가_결과 조건 리스트 조회 :: 시행연도
	public List<Map<String, Object>> searchSrvyEnfcYyList(Map<String, Object> params) throws BizException
	{
		return dao.selectList("srvy.workCharEvlRsltSrch.searchSrvyEnfcYyList", params);
	}
	
	// 근로자_특성_평가_결과 재평가
	public void saveSrvyRetry(Map<String, Object> params) throws BizException
	{	
		SessionVO vo = GEUtil.getSessionVO();		
		params.put("userId", vo.getUserId());
		
		log.info("jcw 재평가 처리 전 params :: {} ", params);
		String retryAbleYn = dao.selectOne("srvy.workCharEvlRsltSrch.chkSrvyRetryBefore", params);
		log.info("jcw 재평가 처리 전 체크 retryAbleYn :: {} ", retryAbleYn);
		
		
		if (retryAbleYn.isEmpty() || "N".equals(retryAbleYn)) {
			throw new BizException("ECOM999", new String[] {"재평가 대상이 아닙니다."});
		}
		
		int saveCnt = 0;		
		saveCnt = dao.insert("srvy.workCharEvlRsltSrch.saveSrvyRetry", params);
		
		if(saveCnt == 0) {
			throw new BizException("ECOM999", new String[]{"설문 결과 저장이 실패하였습니다."});
		}
	}
	
	// jcw test logic :: 근로자_특성_평가_결과 저장
	public void saveWorkCharEvlRslt (String srvyNo, String srvyRd, String trgtUserId, String sexCd, String comOrgId) throws BizException
	{
		
		workCharEvlAnalSerivce.saveWorkCharEvlRsltTdo(srvyNo, srvyRd, trgtUserId, sexCd, comOrgId);
		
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
