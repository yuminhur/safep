package com.dksys.shem.web.srvy.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dksys.shem.api.domain.RtnMsg;
import com.dksys.shem.exception.BizException;
import com.dksys.shem.web.srvy.service.SrvyPrcsService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/ses")
public class SrvyPrcsController {

	@Autowired
	private SrvyPrcsService srvyPrcsService;
	
	@RequestMapping("/srvy/srvyPrcs/searchQustList.ss")
	public RtnMsg<Map<String, Object>> searchQustList(@RequestBody Map<String, Object> params)throws BizException{
		
		List<Map<String,Object>> qustList = srvyPrcsService.searchQustList(params);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
        Map<String, Object> rtnMap = new HashMap<>();

        rtnMap.put("qustList", qustList);
        rtnMsg.setRtnData(rtnMap);

        return rtnMsg;

	}
	
	@RequestMapping("/srvy/srvyPrcs/saveEvlRslt.ss")
	public RtnMsg saveEvlRslt(@RequestBody Map<String, Object> params)throws BizException{
		
		srvyPrcsService.saveEvlRslt(params);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
        Map<String, Object> rtnMap = new HashMap<>();

        rtnMsg.setRtnData(rtnMap);

        return rtnMsg;

	}


	
}
