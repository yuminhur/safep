package com.dksys.shem.web.test.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dksys.shem.api.domain.RtnMsg;
import com.dksys.shem.web.test.service.SafetyTestService;

@RestController
public class SafetyTestController {
	
	@Autowired
	private SafetyTestService safetyTestService;
	
	@RequestMapping("/sps/test.sp")
	public RtnMsg<Map<String, Object>> test()
	{
		System.out.println("jcw Test print!! ");
		
		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("result", "server res!!");
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		rtnMsg.setRtnData(rtnMap);
		
		return rtnMsg;
	}
	
	@RequestMapping("/sps/safetyTest.sp")
	public RtnMsg<Map<String, Object>> safetyTest(@RequestBody Map<String, Object> params)
	{
		System.out.println("jcw safetyTest print!! ");
		
		List<Map<String, Object>> result = safetyTestService.safetyTest(params);
		
		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("result", result);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		rtnMsg.setRtnData(rtnMap);
		
		return rtnMsg;
	}

}
