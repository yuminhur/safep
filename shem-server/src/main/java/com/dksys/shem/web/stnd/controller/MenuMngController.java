package com.dongkuk.eim.web.stnd.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dongkuk.eim.api.domain.RtnMsg;
import com.dongkuk.eim.exception.BizException;
import com.dongkuk.eim.web.stnd.service.MenuMngService;

@RestController
public class MenuMngController
{
	private final Logger log = LogManager.getLogger(this.getClass());
	
	@Autowired
	private MenuMngService menuMngService;
	
	// 메뉴_관리 조회 : menuBase
	@RequestMapping("/sys/stnd/menuMng/searchMenuBaseList.sm")
	public RtnMsg<Map<String, Object>> searchMenuBaseList(@RequestBody Map<String, Object> params) throws BizException
	{	
		List<Map<String, Object>> menuBaseList = menuMngService.searchMenuBaseList(params);
		
		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("menuBaseList", menuBaseList);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<Map<String, Object>>();		
		rtnMsg.setRtnData(rtnMap);
		
		return rtnMsg;
	}
	
	// 메뉴_관리 중복 체크 : menuBase
	@RequestMapping("/sys/stnd/menuMng/chkDupSaveBase.sm")
	public RtnMsg<Map<String, Object>> chkDupSaveBase(@RequestBody List<Map<String, Object>> params) throws BizException
	{	
		int dupCnt = 0;
		
		for(int i=0; i < params.size(); i++) {
			dupCnt += menuMngService.chkDupSaveBase(params.get(i));
		}
		
		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("dupCnt", dupCnt);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<Map<String, Object>>();		
		rtnMsg.setRtnData(rtnMap);
		
		return rtnMsg;
	}
	
	// 메뉴_관리 저장 : menuBase
	@RequestMapping("/sys/stnd/menuMng/saveMenuBaseList.sm")
	public RtnMsg<Map<String, Object>> saveMenuBaseList(@RequestBody List<Map<String, Object>> params) throws BizException
	{	
		menuMngService.saveMenuBaseList(params);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		
		return rtnMsg;
	}
	
}

