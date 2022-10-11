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
import com.dongkuk.eim.web.stnd.service.MenuRoleMngService;

@RestController
@RequestMapping("/sys")
public class MenuRoleMngController
{
    private final Logger log = LogManager.getLogger(this.getClass());
	
	@Autowired
	private MenuRoleMngService menuRoleMngService;
	
	//메뉴기본목록 조회
	@RequestMapping("/stnd/menuRoleMng/searchMenuBaseList.sm")
	public RtnMsg<Map<String, Object>> searchMenuBaseList(@RequestBody Map<String, Object> params) throws BizException
	{	
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<Map<String, Object>>();		
		Map<String, Object> rtnMap = new HashMap<>();
		
		List<Map<String, Object>> resultList = menuRoleMngService.searchMenuBaseList(params);
		
		rtnMap.put("resultList", resultList);
		rtnMsg.setRtnData(rtnMap);
		return rtnMsg;
	}

	//메뉴기본목록 조회
	@RequestMapping("/stnd/menuRoleMng/searchMenuRoleList.sm")
	public RtnMsg<Map<String, Object>> searchMenuRoleList(@RequestBody Map<String, Object> params) throws BizException
	{	
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<Map<String, Object>>();		
		Map<String, Object> rtnMap = new HashMap<>();
		
		List<Map<String, Object>> resultList = menuRoleMngService.searchMenuRoleList(params);
		
		rtnMap.put("resultList", resultList);
		rtnMsg.setRtnData(rtnMap);
		return rtnMsg;
	}
	
	//역할코드목록 조회
	@RequestMapping("/stnd/menuRoleMng/searchRoleCdList.sm")
	public RtnMsg<Map<String, Object>> searchRoleCdList(@RequestBody Map<String, Object> params) throws BizException
	{	
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<Map<String, Object>>();		
		Map<String, Object> rtnMap = new HashMap<>();
		
		List<Map<String, Object>> resultList = menuRoleMngService.searchRoleCdList(params);
		
		rtnMap.put("resultList", resultList);
		rtnMsg.setRtnData(rtnMap);
		return rtnMsg;
	}
	
	//메뉴역할 저장

	@RequestMapping("/stnd/menuRoleMng/saveMenuRoleList.sm")
	public RtnMsg<Map<String, Object>> saveMenuRoleList(@RequestBody Map<String, Object> params) throws BizException
	{	
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<Map<String, Object>>();
		
		menuRoleMngService.saveMenuRoleList(params);
		
		return rtnMsg;
	}
}

