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
import com.dksys.shem.web.stnd.service.RoleMngService;

@RestController
public class RoleMngController
{
	private final Logger log = LogManager.getLogger(this.getClass());
	
	@Autowired
	private RoleMngService roleMngService;
	
	// 역할_관리 조회 : roleBase
	@RequestMapping("/sys/stnd/roleMng/searchRoleBaseList.sm")
	public RtnMsg<Map<String, Object>> searchRoleBaseList(@RequestBody Map<String, Object> params) throws BizException
	{	
		List<Map<String, Object>> roleBaseList = roleMngService.searchRoleBaseList(params);
		
		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("roleBaseList", roleBaseList);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<Map<String, Object>>();		
		rtnMsg.setRtnData(rtnMap);
		
		return rtnMsg;
	}
	
	// 역할_관리 중복 체크 : roleBase
	@RequestMapping("/sys/stnd/roleMng/chkDupSaveBase.sm")
	public RtnMsg<Map<String, Object>> chkDupSaveBase(@RequestBody List<Map<String, Object>> params) throws BizException
	{	
		int dupCnt = 0;
		
		for(int i=0; i < params.size(); i++) {
			dupCnt += roleMngService.chkDupSaveBase(params.get(i));
		}
		
		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("dupCnt", dupCnt);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<Map<String, Object>>();		
		rtnMsg.setRtnData(rtnMap);
		
		return rtnMsg;
	}
	
	// 역할_관리 저장 : roleBase
	@RequestMapping("/sys/stnd/roleMng/saveRoleBaseList.sm")
	public RtnMsg<Map<String, Object>> saveRoleBaseList(@RequestBody List<Map<String, Object>> params) throws BizException
	{
		
		for(int i = 0; i < params.size(); i++) {
			
			switch(String.valueOf(params.get(i).get("crud"))) {
				case "I":
					roleMngService.insertRoleBaseList(params.get(i));
				break;
				case "U":
					roleMngService.updateRoleBaseList(params.get(i));
				break;
//				case "D":
//					roleMngService.deleteRoleBaseList(params.get(i));
//				break;
			}
		}		
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		
		return rtnMsg;
	}
	
}

