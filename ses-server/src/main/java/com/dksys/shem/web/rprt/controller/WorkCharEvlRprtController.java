package com.dksys.shem.web.rprt.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dksys.shem.api.domain.RtnMsg;
import com.dksys.shem.exception.BizException;
import com.dksys.shem.web.rprt.service.WorkCharEvlRprtService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/ses")
public class WorkCharEvlRprtController {

	@Autowired
	private WorkCharEvlRprtService workCharEvlRprtService;
	
	@RequestMapping("/rprt/workCharEvlRprt/searchWorkCharRprtList.ss")
	public RtnMsg<Map<String, Object>> searchWorkCharRprtList(@RequestBody  Map<String, Object> params) throws BizException{
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
        Map<String, Object> rtnMap = new HashMap<>();
		
		System.out.println("params얌"+params);
		
		List<Map<String, Object>> workCharRprtList = workCharEvlRprtService.searchWorkCharRprtList(params);
		System.out.println("workCharRprtList얌"+workCharRprtList);
		
		rtnMap.put("workCharRprtList", workCharRprtList);
        rtnMsg.setRtnData(rtnMap);
		return rtnMsg;
	}
}
