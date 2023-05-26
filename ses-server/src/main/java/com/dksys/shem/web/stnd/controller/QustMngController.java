package com.dksys.shem.web.stnd.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dksys.shem.api.domain.RtnMsg;
import com.dksys.shem.web.stnd.service.QustMngService;

@RequestMapping("/ses")
@RestController
public class QustMngController
{
	@Autowired
	private QustMngService qustMngService;
	
	@RequestMapping("/stnd/qustMng/searchQustInfo.ss")
	public RtnMsg<Map<String, Object>> searchQustInfo(@RequestBody Map<String, String> params)
	{
		
 		String qustChngAvailYn                 = qustMngService.searchQustChngAvailYn(params);
		
 		List<Map<String, String>> qustTypeList = qustMngService.searchQustType(params);

 		List<Map<String, String>> qustList     = qustMngService.searchQust(params);
		
 		List<Map<String, String>> examList     = qustMngService.searchExam(params);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		Map<String, Object> rtnMap = new HashMap<>();
		
		rtnMap.put("qustChngYn"  , qustChngAvailYn);
		rtnMap.put("qustTypeList", qustTypeList);
		rtnMap.put("qustList"    , qustList);
		rtnMap.put("examList"    , examList);
		rtnMsg.setRtnData(rtnMap);
		
		return rtnMsg;
	}
	
	@RequestMapping("/stnd/qustMng/searchQustTypeGrp.ss")
	public RtnMsg<Map<String, Object>> searchQustTypeGrp(@RequestBody Map<String, String> params)
	{
		List<Map<String, String>> qustTypeGrpList = qustMngService.searchQustTypeGrp(params);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		Map<String, Object> rtnMap = new HashMap<>();
		
		rtnMap.put("qustTypeGrpList", qustTypeGrpList);
		rtnMsg.setRtnData(rtnMap);
		
		return rtnMsg;
	}
	
	@RequestMapping("/stnd/qustMng/searchQustType.ss")
	public RtnMsg<Map<String, Object>> searchQustType(@RequestBody Map<String, String> params)
	{
		List<Map<String, String>> qustTypeList = qustMngService.searchQustType(params);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		Map<String, Object> rtnMap = new HashMap<>();
		
		rtnMap.put("qustTypeList", qustTypeList);
		rtnMsg.setRtnData(rtnMap);
		
		return rtnMsg;
	}
	
	@RequestMapping("/stnd/qustMng/searchQust.ss")
	public RtnMsg<Map<String, Object>> searchQust(@RequestBody Map<String, String> params)
	{
		List<Map<String, String>> qustList = qustMngService.searchQust(params);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		Map<String, Object> rtnMap = new HashMap<>();
		
		rtnMap.put("qustList", qustList);
		rtnMsg.setRtnData(rtnMap);
		
		return rtnMsg;
	}
	
	@RequestMapping("/stnd/qustMng/searchExam.ss")
	public RtnMsg<Map<String, Object>> searchExam(@RequestBody Map<String, String> params)
	{
		List<Map<String, String>> examList = qustMngService.searchExam(params);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		Map<String, Object> rtnMap = new HashMap<>();
		
		rtnMap.put("examList", examList);
		rtnMsg.setRtnData(rtnMap);
		
		return rtnMsg;
	}
	
	@RequestMapping("/stnd/qustMng/insertQustBase.ss")
	public RtnMsg<Map<String, Object>> insertQustBase(@RequestBody Map<String, Object> params)
	{
		qustMngService.insertQustBase(params);
		
		return new RtnMsg<>();
	}
}
