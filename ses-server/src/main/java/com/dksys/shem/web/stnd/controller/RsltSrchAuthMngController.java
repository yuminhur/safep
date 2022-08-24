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
	@RequestMapping("/stnd/rsltSrchAuthMng/searchRsltSrchAuthBaseList.ss")
	public RtnMsg<Map<String, Object>> searchRsltSrchAuthBaseList(@RequestBody Map<String, Object> params) throws BizException{
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
        Map<String, Object> rtnMap = new HashMap<>();
		
        List<Map<String, Object>> rsltSrchAuthList = rsltSrchAuthMngService.searchRsltSrchAuthBaseList(params);
        
        if(rsltSrchAuthList.size()==0) 
        {
        	throw new BizException("ECOM025");
        }else 
        {
	        if ( "Y".equals(params.get("paging")) ) 
	        {
	        	rtnMsg.setTotalCount(rsltSrchAuthMngService.searchRsltSrchAuthBaseTotalCount(params));
	        }		
        }
		rtnMap.put("rsltSrchAuthList", rsltSrchAuthList);
        rtnMsg.setRtnData(rtnMap);
                
		return rtnMsg;
	}
	//설문명 조회
	@RequestMapping("/stnd/rsltSrchAuthMng/searchSrvyNm.ss")
	public RtnMsg<Map<String, Object>> searchSrvyNm(@RequestBody Map<String, Object> params) throws BizException{
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
        Map<String, Object> rtnMap = new HashMap<>();
		
        List<Map<String, Object>> srvyNmList = rsltSrchAuthMngService.searchSrvyNm(params);
        
		rtnMap.put("srvyNmList", srvyNmList);
        rtnMsg.setRtnData(rtnMap);
                
		return rtnMsg;
	}
	//결과조회권한 상세 조회
	@RequestMapping("/stnd/rsltSrchAuthMng/searchRsltSrchAuthDetlList.ss")
	public RtnMsg<Map<String, Object>> searchRsltSrchAuthDetlList(@RequestBody Map<String, Object> params) throws BizException{
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
        Map<String, Object> rtnMap = new HashMap<>();
        
        List<Map<String, Object>> rsltSrchAuthList = rsltSrchAuthMngService.searchRsltSrchAuthDetlList(params);
        
        if(rsltSrchAuthList.size()==0) 
        {
        	throw new BizException("ECOM028");
        }else 
        {
	        if ( "Y".equals(params.get("paging")) ) 
	        {
	        	rtnMsg.setTotalCount(rsltSrchAuthMngService.searchRsltSrchAuthDetlTotalCount(params));
	        }		
        }
		rtnMap.put("rsltSrchAuthList", rsltSrchAuthList);
        rtnMsg.setRtnData(rtnMap);
                
		return rtnMsg;
	}
	//결과조회권한 저장
	@RequestMapping("/stnd/rsltSrchAuthMng/saveRsltSrchAuthData.ss")
	public RtnMsg<Map<String, Object>> saveRsltSrchAuthData(@RequestBody Map<String, Object> params) throws BizException{
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		
        rsltSrchAuthMngService.saveRsltSrchAuthData(params);
        
		return rtnMsg;
	}
}
