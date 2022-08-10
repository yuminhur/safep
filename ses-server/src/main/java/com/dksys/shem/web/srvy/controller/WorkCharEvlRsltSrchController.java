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
	public RtnMsg<Map<String, Object>> searchTest(@RequestBody Map<String, Object> params) throws BizException
	{
		// jcw test data
		log.info("jcw :: searchTest.ss");
		String srvyNo		= "1";
		String srvyRd		= "1";
		String trgtUserId	= "soonyong.hong";
				
		List<Map<String, Object>> result = workCharEvlRsltSrchService.searchWorkCharEvlRslt(srvyNo, srvyRd, trgtUserId);
				
		RtnMsg<Map<String, Object>> RtnMsg = new RtnMsg<Map<String, Object>>();
		Map<String, Object> rtnMap = new HashMap<>();
		
		rtnMap.put("result", result);
		RtnMsg.setRtnData(rtnMap);

		log.info("jcw :: searchTest.ss / result :: " + result);
		
		return RtnMsg;
	}
	
	// jcw test logic :: 근로자_특성_평가_결과 저장
	@RequestMapping("/ses/srvy/saveWorkCharEvlRsltTest.ss")
	public void saveWorkCharEvlRsltTest (@RequestBody Map<String, Object> params) throws BizException {
		
		log.info("jcw jcw test logic :: 근로자_특성_평가_결과 저장 params :: {}", params);
		
		String srvyNo		= "1";
		String srvyRd		= "1";
		String trgtUserId	= "soonyong.hong";
		
		workCharEvlRsltSrchService.saveWorkCharEvlRslt(srvyNo, srvyRd, trgtUserId);
	}
	
}
