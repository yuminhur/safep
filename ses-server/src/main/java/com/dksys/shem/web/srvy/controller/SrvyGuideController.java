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
import com.dksys.shem.web.srvy.service.SrvyGuideService;

@RestController
@RequestMapping("/ses")
public class SrvyGuideController {

	@Autowired
	private SrvyGuideService srvyGuideService;
	

	@RequestMapping("/srvy/srvyGuide/searchSrvyInfo.ss")
	public RtnMsg<Map<String, Object>> searchSrvyInfo(@RequestBody  Map<String, Object> params) throws BizException{
		
		Map<String,Object> srvyInfo = srvyGuideService.searchSrvyInfo(params);
		
		if(srvyInfo.size()==0) {
			throw new BizException("ECOM028");
		}
		
 	    RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
        Map<String, Object> rtnMap = new HashMap<>();

        rtnMap.put("srvyInfo", srvyInfo);
        rtnMsg.setRtnData(rtnMap);

        return rtnMsg;

	}
	
	
	
	@RequestMapping("/srvy/srvyGuide/getNewSrvyInfoList.ss")
	public RtnMsg<Map<String, Object>> getNewSrvyInfoList(@RequestBody  Map<String, Object> params) throws BizException{
 		 List<Map<String, Object>>  newSrvyInfo = srvyGuideService.getNewSrvyInfoList(params);

		if ( newSrvyInfo == null) {
			throw new BizException("ECOM028");
		}
		
 	    RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
        Map<String, Object> rtnMap = new HashMap<>();

        rtnMap.put("srvyInfo", newSrvyInfo);
        rtnMsg.setRtnData(rtnMap);

        return rtnMsg;

	}
	
	
	
	
	
	
	
	
	
}
