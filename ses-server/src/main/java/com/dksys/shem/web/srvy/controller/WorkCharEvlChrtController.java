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
import com.dksys.shem.web.srvy.service.WorkCharEvlChrtService;

@RestController
public class WorkCharEvlChrtController
{
	private final Logger log = LogManager.getLogger(this.getClass());
	
	@Autowired
	private WorkCharEvlChrtService workCharEvlChrtService;
	
	// 근로자_특성_평가_분석표 조회
	@RequestMapping("/ses/srvy/workCharEvlAnal/searchWorkCharEvlChrt.ss")
	public RtnMsg<Map<String, Object>> searchWorkCharEvlChrt(@RequestBody Map<String, Object> params) throws BizException
	{	
		log.info("jcw 분석표 조회 :: {} ", params);
		
		this.chkValid(params);
		
		// 안전/불안전행동 지수, 등급, 주의력과의 관계
		Map<String, Object> bhvrIdx = workCharEvlChrtService.searchBhvrIdx(params);
		
		// 이탈행동 문항수 및 등급
		Map<String, Object> brkIdx = workCharEvlChrtService.searchBrkIdx(params);
		
		// 안전소양 지수, 합계, 등급
		Map<String, Object> knlgIdx = workCharEvlChrtService.searchKnlgIdx(params);
				
		// 최근 3년 사고 경험 정도 (질문, 점수)
		List<Map<String, Object>> acdtDgr = workCharEvlChrtService.searchAcdtDgr(params);
				
		Map<String, Object> rtnMap = new HashMap<>();		
		rtnMap.put("bhvrIdx", bhvrIdx);
		rtnMap.put("brkIdx", brkIdx);
		rtnMap.put("knlgIdx", knlgIdx);
		rtnMap.put("acdtDgr", acdtDgr);
		
		RtnMsg<Map<String, Object>> RtnMsg = new RtnMsg<Map<String, Object>>();
		RtnMsg.setRtnData(rtnMap);

		log.info("jcw :: searchTest.ss / bhvrIdx :: " + bhvrIdx);
		log.info("jcw :: searchTest.ss / knlgIdx :: " + brkIdx);
		log.info("jcw :: searchTest.ss / knlgIdx :: " + knlgIdx);
		log.info("jcw :: searchTest.ss / AcdtDgr :: " + acdtDgr);
		
		return RtnMsg;
	}
		
	private void chkValid(Map<String, Object> params) throws BizException {
		
		String srvyNo 		= (String)params.get("srvyNo");
		String srvyRd 		= (String)params.get("srvyRd");
		String trgtUserId 	= (String)params.get("trgtUserId");
		
		if (srvyNo.isEmpty()) {
			throw new BizException("ECOM999", new String[]{"설문번호 값이 누락되었습니다."});
		}
		
		if (srvyRd.isEmpty()) {
			throw new BizException("ECOM999", new String[]{"설문회차 값이 누락되었습니다."});
		}
		
		if (trgtUserId.isEmpty()) {
			throw new BizException("ECOM999", new String[]{"사용자id 값이 누락되었습니다."});
		}
		
	}
	
}
