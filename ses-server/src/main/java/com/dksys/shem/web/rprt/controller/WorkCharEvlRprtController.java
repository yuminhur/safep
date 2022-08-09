package com.dksys.shem.web.rprt.controller;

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
import com.dksys.shem.web.rprt.service.WorkCharEvlRprtService;

@RestController
@RequestMapping("/ses")
public class WorkCharEvlRprtController {

	private final Logger log = LogManager.getLogger(this.getClass());
	
	@Autowired
	private WorkCharEvlRprtService workCharEvlRprtService;
	
	@RequestMapping("/rprt/workCharEvlRprt/searchWorkCharRprtList.ss")
	public RtnMsg<Map<String, Object>> searchWorkCharRprtList(@RequestBody Map<String, Object> params) throws BizException{
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
        Map<String, Object> rtnMap = new HashMap<>();
		log.info(params);
        List<Map<String, Object>> workCharRprtList = workCharEvlRprtService.searchWorkCharRprtList(params);
        if ( "Y".equals(params.get("paging")) ) {
        	rtnMsg.setTotalCount(workCharEvlRprtService.searchWorkCharRprtTotalCount(params));
        }
		
		rtnMap.put("workCharRprtList", workCharRprtList);
        rtnMsg.setRtnData(rtnMap);
                
		return rtnMsg;
	}
}
