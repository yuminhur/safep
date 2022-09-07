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
import com.dksys.shem.web.stnd.service.SrvyTrgtMngService;
import com.tmax.tibero.Debug;

@RestController
@RequestMapping("/ses")
public class SrvyTrgtMngController {
	@Resource(name="sqlSessionTemplate")
    private SqlSessionTemplate dao;
	
	private final Logger log = LogManager.getLogger(this.getClass());
	
	@Autowired
	private SrvyTrgtMngService srvyTrgtMngService;
	
	//설문대상 조회
	@RequestMapping("/stnd/srvyTrgtMng/searchSrvyTrgtBaseList.ss")
	public RtnMsg<Map<String, Object>> searchSrvyTrgtBaseList(@RequestBody Map<String, Object> params) throws BizException
	{	
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
        Map<String, Object> rtnMap = new HashMap<>();
		
        List<Map<String, Object>> srvyTrgtList = srvyTrgtMngService.searchSrvyTrgtBaseList(params);
        
        if(srvyTrgtList.size()==0) 
        {
        	throw new BizException("ECOM025");
        }else 
        {
	        if ( "Y".equals(params.get("paging")) ) 
	        {
	        	rtnMsg.setTotalCount(srvyTrgtMngService.searchSrvyTrgtBaseTotalCount(params));
	        }		
        }
		rtnMap.put("srvyTrgtList", srvyTrgtList);
        rtnMsg.setRtnData(rtnMap);
                
		return rtnMsg;
	}
	//설문대상 상세 조회
	@RequestMapping("/stnd/srvyTrgtMng/searchSrvyTrgtDetlList.ss")
	public RtnMsg<Map<String, Object>> searchSrvyTrgtDetlList(@RequestBody Map<String, Object> params) throws BizException{
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
        Map<String, Object> rtnMap = new HashMap<>();
		
        List<Map<String, Object>> srchRsltList = srvyTrgtMngService.searchSrvyTrgtDetlList(params);
        
        if(srchRsltList.size()==0) 
        {
        	throw new BizException("ECOM028");
        }else 
        {
	        if ( "Y".equals(params.get("paging")) ) 
	        {
	        	rtnMsg.setTotalCount(srvyTrgtMngService.searchSrvyTrgtDetlTotalCount(params));
	        }		
        }
		rtnMap.put("srchRsltList", srchRsltList);
        rtnMsg.setRtnData(rtnMap);
                
		return rtnMsg;
	}
	//설문대상 저장
	@RequestMapping("/stnd/srvyTrgtMng/saveSrvyTrgtData.ss")
	public RtnMsg<Map<String, Object>> saveSrvyTrgtData(@RequestBody Map<String, Object> params) throws BizException{
				
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();		
		srvyTrgtMngService.saveSrvyTrgtData(params);
        
		return rtnMsg;
	}
	//설문대상 삭제
	@RequestMapping("/stnd/srvyTrgtMng/deleteSrvyTrgtData.ss")
	public RtnMsg<Map<String, Object>> deleteSrvyTrgtData(@RequestBody Map<String, Object> params) throws BizException{
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		
		srvyTrgtMngService.deleteSrvyTrgtData(params);
        
		return rtnMsg;
	}
}
