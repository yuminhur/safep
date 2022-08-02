package com.dksys.shem.web.srvy.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dksys.shem.api.domain.RtnMsg;
import com.dksys.shem.exception.BizException;
import com.dksys.shem.web.srvy.service.SrvyGuideService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
public class SrvyGuideController {

	@Autowired
	private SrvyGuideService srvyGuideService;
	

	@RequestMapping("/ses/srvy/srvyGuide/searchSrvyInfo.ss")
	public RtnMsg<Map<String, Object>> searchSrvyInfo(@RequestBody  Map<String, Object> params) throws BizException{
		
		Map<String,Object> srvyInfo = srvyGuideService.searchSrvyInfo(params);
		
		System.out.println("params얌"+params);
		System.out.println("srvyInfo"+srvyInfo);
		
 	    RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
        Map<String, Object> rtnMap = new HashMap<>();

        rtnMap.put("srvyInfo", srvyInfo);
        rtnMsg.setRtnData(rtnMap);

        return rtnMsg;

	}
	
}
