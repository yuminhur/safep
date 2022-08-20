package com.dksys.shem.web.srvy.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dksys.shem.api.domain.RtnMsg;
import com.dksys.shem.exception.BizException;
import com.dksys.shem.web.srvy.service.WorkCharEvlRsltSrchService;

@RestController
public class WorkCharEvlRsltSrchController
{
	private final Logger log = LogManager.getLogger(this.getClass());
	
	@Autowired
	private WorkCharEvlRsltSrchService workCharEvlRsltSrchService;
	
	// 근로자_특성_평가_결과 조회
	@RequestMapping("/ses/srvy/workCharEvlRsltSrch/searchWorkCharEvlRslt.ss")
	public RtnMsg<Map<String, Object>> searchWorkCharEvlRslt(@RequestBody Map<String, Object> params) throws BizException
	{		
		List<Map<String, Object>> rsltDataList = workCharEvlRsltSrchService.searchWorkCharEvlRslt(params);
		
		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("rsltDataList", rsltDataList);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<Map<String, Object>>();		
		rtnMsg.setRtnData(rtnMap);
				
		if ( "Y".equals(params.get("paging")) ) {
			rtnMsg.setTotalCount(workCharEvlRsltSrchService.searchWorkCharEvlRsltTotalCount(params));
        }
		
		return rtnMsg;
	}
	
	// 근로자_특성_평가_결과 조건 리스트 조회
	@RequestMapping("/ses/srvy/workCharEvlRsltSrch/searchCdList.ss")
	public RtnMsg<Map<String, Object>> searchCdList() throws BizException
	{
		// 근로자_특성_평가_결과 조건 리스트 조회 :: 설문명
		List<Map<String, Object>> srvyNmList = workCharEvlRsltSrchService.searchSrvyNmList();
		// 근로자_특성_평가_결과 조건 리스트 조회 :: 시행연도
		List<Map<String, Object>> srvyEnfcYyList = workCharEvlRsltSrchService.searchSrvyEnfcYyList();
		
		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("srvyNmList", srvyNmList);
		rtnMap.put("srvyEnfcYyList", srvyEnfcYyList);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		rtnMsg.setRtnData(rtnMap);
		
		return rtnMsg;
	}

	// 근로자_특성_평가_결과 재평가
	@RequestMapping("/ses/srvy/workCharEvlRsltSrch/saveSrvyRetry.ss")
	public void saveSrvyRetry(@RequestBody Map<String, Object> params) throws BizException
	{
		log.info("jcw logic :: 근로자_특성_평가_결과 재평가 params :: {}", params);
		
		workCharEvlRsltSrchService.saveSrvyRetry(params);
		
	}
	
	// jcw test logic :: 근로자_특성_평가_결과 저장
	@RequestMapping("/ses/srvy/saveWorkCharEvlRsltTest.ss")
	public void saveWorkCharEvlRsltTest (@RequestBody Map<String, Object> params) throws BizException
	{
		log.info("jcw test logic :: 근로자_특성_평가_결과 저장 params :: {}", params);
		
		String srvyNo		= String.valueOf(params.get("srvyNo"));
		String srvyRd		= String.valueOf(params.get("srvyRd"));
		String trgtUserId	= String.valueOf(params.get("trgtUserId"));
		String sexCd		= String.valueOf(params.get("sexCd"));
		
		workCharEvlRsltSrchService.saveWorkCharEvlRslt(srvyNo, srvyRd, trgtUserId, sexCd);
	}
	
}

