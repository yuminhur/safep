package com.dksys.shem.web.prps.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dksys.shem.api.domain.RtnMsg;
import com.dksys.shem.exception.BizException;
import com.dksys.shem.web.prps.service.PrpsRegService;

@RestController
public class PrpsRegController {
	
	@Autowired
	private static PrpsRegService prpsRegService; 
	
	@RequestMapping("/sps/prpsReg/searchPrpsInfo")
	public RtnMsg<Map<String, Object>> searchPrpsInfo(@RequestBody Map<String, Object> params) throws BizException {
		
		Map<String, Object> rtnMap = new HashMap<>();		
		rtnMap.put("prpsInfo", prpsRegService.searchPrpsInfo(params));
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();		
		rtnMsg.setRtnData(rtnMap);
		
		return rtnMsg;
		
	}

}
