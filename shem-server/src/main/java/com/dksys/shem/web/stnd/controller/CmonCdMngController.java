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
import com.dksys.shem.web.stnd.service.CmonCdMngService;

@RestController
public class CmonCdMngController
{
	private final Logger log = LogManager.getLogger(this.getClass());
	
	@Autowired
	private CmonCdMngService cmonCdMngService;
	
	// 공통_코드_관리 조회 : cmonCdGrp
	@RequestMapping("/sys/stnd/cmonCdMng/searchCmonCdGrpList.sm")
	public RtnMsg<Map<String, Object>> searchCmonCdGrpList(@RequestBody Map<String, Object> params) throws BizException
	{	
		log.info("jcw 공통코드 조회 테스트 params :: {} ", params);
		List<Map<String, Object>> cmonCdGrpList = cmonCdMngService.searchCmonCdGrpList(params);
		
		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("cmonCdGrpList", cmonCdGrpList);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<Map<String, Object>>();		
		rtnMsg.setRtnData(rtnMap);
		
		return rtnMsg;
	}
	
	// 공통_코드_관리 중복 체크 : cmonCdGrp
	@RequestMapping("/sys/stnd/cmonCdMng/chkDupSaveBase.sm")
	public RtnMsg<Map<String, Object>> chkDupSaveBase(@RequestBody List<Map<String, Object>> params) throws BizException
	{	
		int dupCnt = 0;
		
		for(int i=0; i < params.size(); i++) {
			dupCnt += cmonCdMngService.chkDupSaveBase(params.get(i));
		}
		
		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("dupCnt", dupCnt);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<Map<String, Object>>();		
		rtnMsg.setRtnData(rtnMap);
		
		return rtnMsg;
	}
	
	// 공통_코드_관리 저장 : cmonCdGrp
	@RequestMapping("/sys/stnd/cmonCdMng/saveCmonCdGrpList.sm")
	public RtnMsg<Map<String, Object>> saveCmonCdGrpList(@RequestBody List<Map<String, Object>> params) throws BizException
	{
		
		for(int i = 0; i < params.size(); i++) {
			
			switch(String.valueOf(params.get(i).get("crud"))) {
				case "I":
					cmonCdMngService.insertCmonCdGrpList(params.get(i));
				break;
				case "U":
					cmonCdMngService.updateCmonCdGrpList(params.get(i));
				break;
//				case "D":
//					cmonCdMngService.deleteCmonCdGrpList(params.get(i));
//				break;
			}
		}		
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		
		return rtnMsg;
	}
	
	// 공통_코드_관리 조회 : cmonCdSpec
	@RequestMapping("/sys/stnd/cmonCdMng/searchCmonCdSpecList.sm")
	public RtnMsg<Map<String, Object>> searchCmonCdSpecList(@RequestBody Map<String, Object> params) throws BizException
	{	
		List<Map<String, Object>> cmonCdSpecList = cmonCdMngService.searchCmonCdSpecList(params);
		
		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("cmonCdSpecList", cmonCdSpecList);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<Map<String, Object>>();		
		rtnMsg.setRtnData(rtnMap);
		
		return rtnMsg;
	}
	
	// 공통_코드_관리 중복 체크 : cmonCdSpec
	@RequestMapping("/sys/stnd/cmonCdMng/chkDupSaveDetl.sm")
	public RtnMsg<Map<String, Object>> chkDupSaveDetl(@RequestBody List<Map<String, Object>> params) throws BizException
	{
		int dupCnt = 0;
		
		for(int i=0; i < params.size(); i++) {
			dupCnt += cmonCdMngService.chkDupSaveDetl(params.get(i));
		}
		
		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("dupCnt", dupCnt);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<Map<String, Object>>();		
		rtnMsg.setRtnData(rtnMap);
		
		return rtnMsg;
	}	
	
	// 공통_코드_관리 저장 : cmonCdSpec
	@RequestMapping("/sys/stnd/cmonCdMng/saveCmonCdSpecList.sm")
	public RtnMsg<Map<String, Object>> saveCmonCdSpecList(@RequestBody List<Map<String, Object>> params) throws BizException
	{
		for(int i = 0; i < params.size(); i++) {
			
			switch(String.valueOf(params.get(i).get("crud"))) {
				case "I":
					cmonCdMngService.insertCmonCdSpecList(params.get(i));
				break;
				case "U":
					cmonCdMngService.updateCmonCdSpecList(params.get(i));
				break;
//				case "D":
//					cmonCdMngService.deleteCmonCdSpecList(params.get(i));
//				break;
			}
		}		
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		
		return rtnMsg;
	}
	
}

