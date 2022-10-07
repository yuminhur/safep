package com.dksys.shem.web.test.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dksys.shem.api.domain.RtnMsg;
import com.dksys.shem.exception.BizException;
import com.dksys.shem.web.test.service.FeignTestService;

@RestController
public class FeignTestContorller {
	
	@Autowired
	FeignTestService feignTestService;
	
	@RequestMapping("/sps/testFeign.sp")
	public RtnMsg<Map<String, Object>> testFeign(@RequestBody Map<String, Object> params) throws BizException {
		
		Map<String, Object> rtnMap = new HashMap<>();
//		rtnMap.put("resultFeign", feignTestService.testFeign(params));
//		rtnMap.put("resultFeign2", feignTestService.testFeign2(params));		
		rtnMap.put("filesUpload", feignTestService.filesUpload(params));
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();		
		rtnMsg.setRtnData(rtnMap);
		
		return rtnMsg;
	}

}
