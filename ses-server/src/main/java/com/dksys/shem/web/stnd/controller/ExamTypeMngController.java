package com.dksys.shem.web.stnd.controller;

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
import com.dksys.shem.util.XUtil;
import com.dksys.shem.web.stnd.service.ExamTypeMngService;
import com.dksys.shem.web.stnd.service.SrvyMngService;

@RestController
public class ExamTypeMngController
{
	private final Logger log = LogManager.getLogger(this.getClass());
	
	@Autowired
	private ExamTypeMngService examTypeMngService;
	
	// 보기_유형_관리 조회 : examBase
	@RequestMapping("/ses/stnd/examTypeMng/searchExamBaseList.ss")
	public RtnMsg<Map<String, Object>> searchExamBaseList(@RequestBody Map<String, Object> params) throws BizException
	{	
		log.info("jcw params :: {} ", params);
		List<Map<String, Object>> examBaseList = examTypeMngService.searchExamBaseList(params);
		
		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("examBaseList", examBaseList);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<Map<String, Object>>();		
		rtnMsg.setRtnData(rtnMap);
		
		return rtnMsg;
	}
	
	// 보기_유형_관리 조회 : examDetl
	@RequestMapping("/ses/stnd/examTypeMng/searchExamDetlList.ss")
	public RtnMsg<Map<String, Object>> searchExamDetlList(@RequestBody Map<String, Object> params) throws BizException
	{	
		log.info("jcw params :: {} ", params);
		List<Map<String, Object>> examDetlList = examTypeMngService.searchExamDetlList(params);
		
		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("examDetlList", examDetlList);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<Map<String, Object>>();		
		rtnMsg.setRtnData(rtnMap);
		
		return rtnMsg;
	}
	// 보기_유형_관리 저장
	@RequestMapping("/ses/stnd/examTypeMng/saveExamBase.ss")
	public RtnMsg<Map<String, Object>> saveSrvyBase(@RequestBody Map<String, Object> params) throws BizException
	{
		log.info("jcw params 저장 :: {} ", params);
//		String srvyNo	= String.valueOf(params.get("srvyNo"));
//		String delYn	= String.valueOf(params.get("delYn"));
//		
//		if(XUtil.isEmpty(srvyNo)) {
//			examTypeMngService.insertSrvyBase(params);
//		} else {
//			if("Y".equals(delYn)) {
//				log.info("jcw delYn :: {} ", delYn);
//				examTypeMngService.deleteSrvyBase(params);
//			} else {
//				examTypeMngService.updateSrvyBase(params);
//			}
//		}
//		
//		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		
//		return rtnMsg;
		return null;
	}
	
	
}

