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
import com.dksys.shem.web.stnd.service.UserMngService;

@RestController
@RequestMapping("/sys")
public class UserMngController
{
    private final Logger log = LogManager.getLogger(this.getClass());
	
	@Autowired
	private UserMngService userMngService;
	
	//사용자목록 조회
	@RequestMapping("/stnd/userMng/searchUserList.sm")
	public RtnMsg<Map<String, Object>> searchUserList(@RequestBody Map<String, Object> params) throws BizException
	{	
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<Map<String, Object>>();		
		Map<String, Object> rtnMap = new HashMap<>();
		
		List<Map<String, Object>> resultList = userMngService.searchUserList(params);
		
        if(resultList.size()==0){
        	throw new BizException("ECOM025"); 
    	}else 
        {
	        if ( "Y".equals(params.get("paging")) ){
	        	rtnMsg.setTotalCount(userMngService.searchUserListTotalCount(params));
	        }			
        }
		rtnMap.put("resultList", resultList);
		rtnMsg.setRtnData(rtnMap);
		return rtnMsg;
	}
	
	//비밀번호초기화
	@RequestMapping("/stnd/userMng/pwInit.sm")
	public RtnMsg<Map<String, Object>> pwInit(@RequestBody Map<String, Object> params) throws BizException
	{
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		userMngService.savePwInit(params);
		
		return rtnMsg;
	}
}

