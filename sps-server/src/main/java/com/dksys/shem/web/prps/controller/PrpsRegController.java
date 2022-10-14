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
	private PrpsRegService prpsRegService; 
	
	@RequestMapping("/sps/prps/prpsReg/searchPrpsRegInfo.sp")
	public RtnMsg<Map<String, Object>> searchPrpsRegInfo(@RequestBody Map<String, Object> params) throws BizException {
		
		Map<String, Object> rtnMap = new HashMap<>();		
		rtnMap.put("prpsRegInfo", prpsRegService.searchPrpsRegInfo(params));
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();		
		rtnMsg.setRtnData(rtnMap);
		
		return rtnMsg;
		
	}
	
	@RequestMapping("/sps/prps/prpsReg/deletePrpsRegInfo.sp")
	public RtnMsg<Map<String, Object>> deletePrpsRegInfo(@RequestBody Map<String, Object> params) throws BizException {
		
		
		prpsRegService.deletePrpsRegInfo(params);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		
		return rtnMsg;
		
	}
	
	@RequestMapping("/sps/prps/prpsReg/insertPrpsRegInfo.sp")
	public RtnMsg<Map<String, Object>> insertPrpsRegInfo(@RequestBody Map<String, Object> params) throws BizException {
		
		prpsRegService.insertPrpsRegInfo(params);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		
		return rtnMsg;
	}

}
