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
import com.dksys.shem.web.stnd.service.QustTypeMngService;

@RestController
public class QustTypeMngController
{
	private final Logger log = LogManager.getLogger(this.getClass());
	
	@Autowired
	private QustTypeMngService qustTypeMngService;
	
	// 질문_유형_관리 조회 : srvyDivCd
	@RequestMapping("/ses/stnd/qustTypeMng/searchSrvyDivCdList.ss")
	public RtnMsg<Map<String, Object>> searchSrvyDivCdList() throws BizException
	{	
		List<Map<String, Object>> srvyDivCdList = qustTypeMngService.searchSrvyDivCdList();
		
		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("srvyDivCdList", srvyDivCdList);
		
		RtnMsg<Map<String,Object>> rtnMsg = new RtnMsg<>();
		rtnMsg.setRtnData(rtnMap);
		return rtnMsg;
	}
	
	// 질문_유형_관리 조회 : qustBase
	@RequestMapping("/ses/stnd/qustTypeMng/searchQustBaseList.ss")
	public RtnMsg<Map<String, Object>> searchQustBaseList(@RequestBody Map<String, Object> params) throws BizException
	{	
		List<Map<String, Object>> qustBaseList = qustTypeMngService.searchQustBaseList(params);
		
		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("qustBaseList", qustBaseList);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<Map<String, Object>>();		
		rtnMsg.setRtnData(rtnMap);
		
		return rtnMsg;
	}
	
	// 질문_유형_관리 조회 : qustDetl
	@RequestMapping("/ses/stnd/qustTypeMng/searchQustDetlList.ss")
	public RtnMsg<Map<String, Object>> searchQustDetlList(@RequestBody Map<String, Object> params) throws BizException
	{	
		List<Map<String, Object>> qustDetlList = qustTypeMngService.searchQustDetlList(params);
		
		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("qustDetlList", qustDetlList);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<Map<String, Object>>();		
		rtnMsg.setRtnData(rtnMap);
		
		return rtnMsg;
	}
	
	// 질문_유형_관리 저장 : qustBase
	@RequestMapping("/ses/stnd/qustTypeMng/saveQustBaseList.ss")
	public RtnMsg<Map<String, Object>> saveQustBaseList(@RequestBody List<Map<String, Object>> params) throws BizException
	{
		
		for(int i = 0; i < params.size(); i++) {
			
			switch(String.valueOf(params.get(i).get("crud"))) {
				case "I":
					qustTypeMngService.insertQustBaseList(params.get(i));
				break;
				case "U":
					qustTypeMngService.updateQustBaseList(params.get(i));
				break;
				case "D":
					qustTypeMngService.deleteQustBaseList(params.get(i));
				break;
			}
		}		
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		
		return rtnMsg;
	}
	
	// 질문_유형_관리 저장 : qustDetl
	@RequestMapping("/ses/stnd/qustTypeMng/saveQustDetlList.ss")
	public RtnMsg<Map<String, Object>> saveQustDetlList(@RequestBody List<Map<String, Object>> params) throws BizException
	{
		for(int i = 0; i < params.size(); i++) {
			
			switch(String.valueOf(params.get(i).get("crud"))) {
				case "I":
					qustTypeMngService.insertQustDetlList(params.get(i));
				break;
				case "U":
					qustTypeMngService.updateQustDetlList(params.get(i));
				break;
				case "D":
					qustTypeMngService.deleteQustDetlList(params.get(i));
				break;
			}
		}		
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		
		return rtnMsg;
	}
	
}

