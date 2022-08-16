package com.dksys.shem.web.stnd.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dksys.shem.api.domain.RtnMsg;
import com.dksys.shem.exception.BizException;
import com.dksys.shem.web.stnd.service.RsltSrchAuthMngService;

@RestController
@RequestMapping("/ses")
public class RsltSrchAuthMngController {
	@Resource(name="sqlSessionTemplate")
    private SqlSessionTemplate dao;
	
	private final Logger log = LogManager.getLogger(this.getClass());
	
	@Autowired
	private RsltSrchAuthMngService rsltSrchAuthMngService;
	
	//결과 조회 권한 조회
	@RequestMapping("/stnd/rsltSrchAuthMng/searchRsltSrchAuthList.ss")
	public RtnMsg<Map<String, Object>> searchRsltSrchAuthList(@RequestBody Map<String, Object> params) throws BizException{
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
        Map<String, Object> rtnMap = new HashMap<>();
		
        List<Map<String, Object>> rsltSrchAuthList = rsltSrchAuthMngService.searchRsltSrchAuthList(params);
        
        if(rsltSrchAuthList.size()==0) 
        {
        	throw new BizException("ECOM028");
        }else 
        {
	        if ( "Y".equals(params.get("paging")) ) 
	        {
	        	rtnMsg.setTotalCount(rsltSrchAuthMngService.searchRsltSrchAuthTotalCount(params));
	        }		
        }
		rtnMap.put("rsltSrchAuthList", rsltSrchAuthList);
        rtnMsg.setRtnData(rtnMap);
                
		return rtnMsg;
	}
}
