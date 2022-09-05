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
		List<Map<String, Object>> examDetlList = examTypeMngService.searchExamDetlList(params);
		
		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("examDetlList", examDetlList);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<Map<String, Object>>();		
		rtnMsg.setRtnData(rtnMap);
		
		return rtnMsg;
	}
	
	// 보기_유형_관리 저장 : examBase
	@RequestMapping("/ses/stnd/examTypeMng/saveExamBaseList.ss")
	public RtnMsg<Map<String, Object>> saveExamBaseList(@RequestBody List<Map<String, Object>> params) throws BizException
	{
		
		for(int i = 0; i < params.size(); i++) {
			
			switch(String.valueOf(params.get(i).get("crud"))) {
				case "I":
					examTypeMngService.insertExamBaseList(params.get(i));
				break;
				case "U":
					examTypeMngService.updateExamBaseList(params.get(i));
				break;
				case "D":
					examTypeMngService.deleteExamBaseList(params.get(i));
				break;
			}
		}		
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		
		return rtnMsg;
	}
	
	// 보기_유형_관리 저장 : examDetl
	@RequestMapping("/ses/stnd/examTypeMng/saveExamDetlList.ss")
	public RtnMsg<Map<String, Object>> saveExamDetlList(@RequestBody List<Map<String, Object>> params) throws BizException
	{
		for(int i = 0; i < params.size(); i++) {
			
			switch(String.valueOf(params.get(i).get("crud"))) {
				case "I":
					examTypeMngService.insertExamDetlList(params.get(i));
				break;
				case "U":
					examTypeMngService.updateExamDetlList(params.get(i));
				break;
				case "D":
					examTypeMngService.deleteExamDetlList(params.get(i));
				break;
			}
		}		
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		
		return rtnMsg;
	}
	
}

