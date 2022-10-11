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
import com.dongkuk.eim.web.stnd.service.UserRoleMngService;

@RestController
@RequestMapping("/sys")
public class UserRoleMngController
{
    private final Logger log = LogManager.getLogger(this.getClass());
	
	@Autowired
	private UserRoleMngService userRoleMngService;
	
	//사용자기본목록 조회
	@RequestMapping("/stnd/userRoleMng/searchUserBaseList.sm")
	public RtnMsg<Map<String, Object>> searchUserBaseList(@RequestBody Map<String, Object> params) throws BizException
	{	
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<Map<String, Object>>();		
		Map<String, Object> rtnMap = new HashMap<>();
		
		List<Map<String, Object>> resultList = userRoleMngService.searchUserBaseList(params);
		
        if(resultList.size()==0){
        	throw new BizException("ECOM025"); 
    	}else 
        {
	        if ( "Y".equals(params.get("paging")) ){
	        	rtnMsg.setTotalCount(userRoleMngService.searchUserBaseTotalCount(params));
	        }			
        }
		rtnMap.put("resultList", resultList);
		rtnMsg.setRtnData(rtnMap);
		return rtnMsg;
	}

	//사용자역할목록 조회
	@RequestMapping("/stnd/userRoleMng/searchUserRoleList.sm")
	public RtnMsg<Map<String, Object>> searchUserRoleList(@RequestBody Map<String, Object> params) throws BizException
	{	
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<Map<String, Object>>();		
		Map<String, Object> rtnMap = new HashMap<>();
		
		List<Map<String, Object>> resultList = userRoleMngService.searchUserRoleList(params);
		
        if(resultList.size()==0){
        	throw new BizException("ECOM025"); 
    	}else 
        {
	        if ( "Y".equals(params.get("paging")) ){
	        	rtnMsg.setTotalCount(userRoleMngService.searchUserRoleTotalCount(params));
	        }			
        }
		rtnMap.put("resultList", resultList);
		rtnMsg.setRtnData(rtnMap);
		return rtnMsg;
	}
	
	//역할코드목록 조회
	@RequestMapping("/stnd/userRoleMng/searchRoleCdList.sm")
	public RtnMsg<Map<String, Object>> searchRoleCdList(@RequestBody Map<String, Object> params) throws BizException
	{	
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<Map<String, Object>>();		
		Map<String, Object> rtnMap = new HashMap<>();
		
		List<Map<String, Object>> resultList = userRoleMngService.searchRoleCdList(params);
		
		rtnMap.put("resultList", resultList);
		rtnMsg.setRtnData(rtnMap);
		return rtnMsg;
	}
	
	//사용자역할 저장
	@RequestMapping("/stnd/userRoleMng/saveUserRoleList.sm")
	public RtnMsg<Map<String, Object>> saveUserRoleList(@RequestBody Map<String, Object> params) throws BizException
	{	
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<Map<String, Object>>();
		
		userRoleMngService.saveUserRoleList(params);
		
		return rtnMsg;
	}
}

