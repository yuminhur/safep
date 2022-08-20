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
import com.dksys.shem.web.srvy.service.JobStrsEvlRsltSrchService;

@RestController
public class JobStrsEvlRsltSrchController
{
	private final Logger log = LogManager.getLogger(this.getClass());
	
	@Autowired
	private JobStrsEvlRsltSrchService jobStrsEvlRsltSrchService;
	
	// 직무_스트레스_평가_결과 조회
	@RequestMapping("/ses/srvy/jobStrsEvlRsltSrch/searchJobStrsEvlRslt.ss")
	public RtnMsg<Map<String, Object>> searchJobStrsEvlRslt(@RequestBody Map<String, Object> params) throws BizException
	{		
		List<Map<String, Object>> rsltDataList = jobStrsEvlRsltSrchService.searchJobStrsEvlRslt(params);
		
		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("rsltDataList", rsltDataList);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<Map<String, Object>>();		
		rtnMsg.setRtnData(rtnMap);
				
		if ( "Y".equals(params.get("paging")) ) {
			rtnMsg.setTotalCount(jobStrsEvlRsltSrchService.searchJobStrsEvlRsltTotalCount(params));
        }
		
		return rtnMsg;
	}
	
	// 직무_스트레스_평가_결과 조건 리스트 조회
	@RequestMapping("/ses/srvy/jobStrsEvlRsltSrch/searchCdList.ss")
	public RtnMsg<Map<String, Object>> searchCdList() throws BizException
	{
		// 직무_스트레스_평가_결과 조건 리스트 조회 :: 설문명
		List<Map<String, Object>> srvyNmList = jobStrsEvlRsltSrchService.searchSrvyNmList();
		// 직무_스트레스_평가_결과 조건 리스트 조회 :: 시행연도
		List<Map<String, Object>> srvyEnfcYyList = jobStrsEvlRsltSrchService.searchSrvyEnfcYyList();
		
		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("srvyNmList", srvyNmList);
		rtnMap.put("srvyEnfcYyList", srvyEnfcYyList);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		rtnMsg.setRtnData(rtnMap);
		
		return rtnMsg;
	}

	// 직무_스트레스_평가_결과 재평가
	@RequestMapping("/ses/srvy/jobStrsEvlRsltSrch/saveSrvyRetry.ss")
	public void saveSrvyRetry(@RequestBody Map<String, Object> params) throws BizException
	{
		log.info("jcw logic :: 직무_스트레스_평가_결과 재평가 params :: {}", params);
		
		jobStrsEvlRsltSrchService.saveSrvyRetry(params);
		
	}
	
	// jcw test logic :: 직무_스트레스_평가_결과 저장용 데이터 조회
	@RequestMapping("/ses/srvy/jobStrsEvlAnal/searchJobStrsEvlRsltTdo.ss")
	public RtnMsg<Map<String, Object>> searchJobStrsEvlRsltTdo (@RequestBody Map<String, Object> params) throws BizException
	{
		log.info("jcw test logic :: 직무_스트레스_평가_결과 저장 params :: {}", params);
		
		String srvyNo		= String.valueOf(params.get("srvyNo"));
		String srvyRd		= String.valueOf(params.get("srvyRd"));
		String trgtUserId	= String.valueOf(params.get("trgtUserId"));
		String sexCd		= String.valueOf(params.get("sexCd"));
		
		Map<String, Object> result = jobStrsEvlRsltSrchService.searchJobStrsEvlRsltTdo(srvyNo, srvyRd, trgtUserId, sexCd);
		
		Map<String, Object> rtnMap = new HashMap<>();
		
		rtnMap.put("result", result);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();		
		rtnMsg.setRtnData(rtnMap);
		
		return rtnMsg;
	}
	
	// jcw test logic :: 직무_스트레스_평가_결과 저장
	@RequestMapping("/ses/srvy/jobStrsEvlAnal/saveJobStrsEvlRsltTest.ss")
	public void saveJobStrsEvlRsltTest (@RequestBody Map<String, Object> params) throws BizException
	{
		log.info("jcw test logic :: 직무_스트레스_평가_결과 저장 params :: {}", params);
		
		String srvyNo		= String.valueOf(params.get("srvyNo"));
		String srvyRd		= String.valueOf(params.get("srvyRd"));
		String trgtUserId	= String.valueOf(params.get("trgtUserId"));
		String sexCd		= String.valueOf(params.get("sexCd"));
		
		jobStrsEvlRsltSrchService.saveJobStrsEvlRslt(srvyNo, srvyRd, trgtUserId, sexCd);
	}
	
}

