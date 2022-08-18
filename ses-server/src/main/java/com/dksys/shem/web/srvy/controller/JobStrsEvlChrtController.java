package com.dksys.shem.web.srvy.controller;

import java.util.HashMap;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dksys.shem.api.domain.RtnMsg;
import com.dksys.shem.exception.BizException;
import com.dksys.shem.web.srvy.service.JobStrsEvlChrtService;

@RestController
public class JobStrsEvlChrtController
{
	private final Logger log = LogManager.getLogger(this.getClass());
	
	@Autowired
	private JobStrsEvlChrtService jobStrsEvlChrtService;
	
	// 직무_스트레스_평가_분석표 조회
	@RequestMapping("/ses/srvy/jobStrsEvlAnal/searchJobStrsEvlChrt.ss")
	public RtnMsg<Map<String, Object>> searchJobStrsEvlChrt(@RequestBody Map<String, Object> params) throws BizException
	{	
		this.chkValid(params);
		
		// 직원 정보 조회
		Map<String, Object> trgtUserInfo = jobStrsEvlChrtService.searchTrgtUserInfo(params);
		
//		// 안전/불안전행동 지수, 등급, 주의력과의 관계
//		Map<String, Object> bhvrIdx = jobStrsEvlChrtService.searchBhvrIdx(params);
//		
//		// 이탈행동 문항수 및 등급
//		Map<String, Object> brkIdx = jobStrsEvlChrtService.searchBrkIdx(params);
//		
//		// 안전소양 지수, 합계, 등급
//		Map<String, Object> knlgIdx = jobStrsEvlChrtService.searchKnlgIdx(params);
//				
//		// 최근 3년 사고 경험 정도 (질문, 점수)
//		Map<String, Object> acdtDgr = jobStrsEvlChrtService.searchAcdtDgr(params);
				
		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("trgtUserInfo", trgtUserInfo);
//		rtnMap.put("bhvrIdx", bhvrIdx);
//		rtnMap.put("brkIdx", brkIdx);
//		rtnMap.put("knlgIdx", knlgIdx);
//		rtnMap.put("acdtDgr", acdtDgr);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<Map<String, Object>>();
		rtnMsg.setRtnData(rtnMap);
		
		return rtnMsg;
	}
		
	private void chkValid(Map<String, Object> params) throws BizException {
				
		String srvyNo 		= String.valueOf(params.get("srvyNo"));
		String srvyRd 		= String.valueOf(params.get("srvyRd"));
		String trgtUserId 	= String.valueOf(params.get("trgtUserId"));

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
