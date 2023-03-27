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
import com.dksys.shem.util.XUtil;
import com.dksys.shem.web.stnd.service.SrvyMngService;

@RestController
public class SrvyMngController
{
	private final Logger log = LogManager.getLogger(this.getClass());
	
	@Autowired
	private SrvyMngService srvyMngService;
	
	// 설문_관리 조회
	@RequestMapping("/ses/stnd/srvyMng/searchSrvyMngList.ss")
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
	
	// 설문_관리 저장
	@RequestMapping("/ses/stnd/srvyMng/saveSrvyBase.ss")
	public RtnMsg<Map<String, Object>> saveSrvyBase(@RequestBody Map<String, Object> params) throws BizException
	{
		log.info("jcw params 저장 :: {} ", params);
		String srvyNo	= String.valueOf(params.get("srvyNo"));
		String delYn	= String.valueOf(params.get("delYn"));
		
		if(XUtil.isEmpty(srvyNo)) {
			srvyMngService.insertSrvyBase(params);
		} else {
			if("Y".equals(delYn)) {
				log.info("jcw delYn :: {} ", delYn);
				srvyMngService.deleteSrvyBase(params);
			} else {
				srvyMngService.updateSrvyBase(params);
			}
		}
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		
		return rtnMsg;
	}
	
	// 설문_관리 팝업 조회
	@RequestMapping("/ses/stnd/srvyMng/searchSrvyBase.ss")
	public RtnMsg<Map<String, Object>> searchSrvyBase(@RequestBody Map<String, Object> params) throws BizException
	{	
		log.info("jcw 팝업 조회  params :: {} ", params);
		String srvyNo = String.valueOf(params.get("srvyNo"));
		
		log.info("jcw 팝업 조회  srvyNo :: {} ", srvyNo);
		
		Map<String, Object> srvyBase = new HashMap<>();
		
		if(XUtil.isEmpty(srvyNo)) {			
			throw new BizException("ECOM999", new String[]{"설문번호가 존재하지 않습니다."});			
		} else {
			srvyBase.put("srvyBase", srvyMngService.searchSrvyBase(params));
		}
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();		
		rtnMsg.setRtnData(srvyBase);
		
		return rtnMsg;
	}
	
	// 설문_관리 조회 : 시행연도
	@RequestMapping("/ses/stnd/srvyMng/srvyEnfcYyList.ss")
	public RtnMsg<Map<String, Object>> searchSrvyEnfcYyList() throws BizException
	{	
		
		// 설문_관리 조건 리스트 조회 :: 시행연도
		List<Map<String, Object>> srvyEnfcYyList 	= srvyMngService.searchSrvyEnfcYyList();
		
		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("srvyEnfcYyList", srvyEnfcYyList);
				
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		rtnMsg.setRtnData(rtnMap);
		
		return rtnMsg;
	}
	
	// 설문_관리 등록 팝업 :: 기타 코드 조회
	@RequestMapping("/ses/stnd/srvyMng/searchCdList.ss")
	public RtnMsg<Map<String, Object>> searchCdList(@RequestBody Map<String, Object> params) throws BizException
	{	
		
		List<Map<String, Object>> refList 			= srvyMngService.searchRefList(params);
		List<Map<String, Object>> qustTypeGrpList 	= srvyMngService.searchQustTypeGrpList(params);
		
		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("refList", refList);
		rtnMap.put("qustTypeGrpList", qustTypeGrpList);
				
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		rtnMsg.setRtnData(rtnMap);
		
		return rtnMsg;
	}
	
}

