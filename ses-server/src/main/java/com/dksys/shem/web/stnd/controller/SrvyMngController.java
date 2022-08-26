package com.dksys.shem.web.stnd.controller;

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
import com.dksys.shem.web.stnd.service.SrvyMngService;

@RestController
public class SrvyMngController
{
	private final Logger log = LogManager.getLogger(this.getClass());
	
	@Autowired
	private SrvyMngService srvyMngService;
	
	// 설문_관리 조회
	@RequestMapping("/ses/srvy/srvyMng/searchSrvyMngList.ss")
	public RtnMsg<Map<String, Object>> searchSrvyMngList(@RequestBody Map<String, Object> params) throws BizException
	{	
		log.info("jcw params :: {} ", params);
		List<Map<String, Object>> srvyMngList = srvyMngService.searchSrvyMngList(params);
		
		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("srvyMngList", srvyMngList);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<Map<String, Object>>();		
		rtnMsg.setRtnData(rtnMap);
				
		if ( "Y".equals(params.get("paging")) ) {
			rtnMsg.setTotalCount(srvyMngService.searchSrvyMngListTotalCount(params));
        }
		
		return rtnMsg;
	}
	
	// 설문_관리 조회 : 시행연도
	@RequestMapping("/ses/srvy/srvyMng/searchCdList.ss")
	public RtnMsg<Map<String, Object>> searchCdList() throws BizException
	{
		
		List<Map<String, Object>> srvyEnfcYyList = srvyMngService.searchSrvyEnfcYyList();
		
		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("srvyEnfcYyList", srvyEnfcYyList);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		rtnMsg.setRtnData(rtnMap);
		
		return rtnMsg;
	}
	
}

