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
import com.dksys.shem.web.stnd.service.EvlExecStatService;

@RestController
@RequestMapping("/ses")
public class evlExecStatController {
	@Resource(name="sqlSessionTemplate")
    private SqlSessionTemplate dao;
	
	private final Logger log = LogManager.getLogger(this.getClass());
	
	   
    @Autowired
    private EvlExecStatService evlExecStatService;
    
    //평가실시현황 조회
    @RequestMapping("/stnd/evlExecStat/searchEvlExecStat.ss")
    public RtnMsg<Map<String, Object>> searchEvlExecStat(@RequestBody Map<String, Object> params) throws BizException{
       
       RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
         Map<String, Object> rtnMap = new HashMap<>();
       
         List<Map<String, Object>> evlExecStatList = evlExecStatService.searchEvlExecStat(params);
         
         if(evlExecStatList.size()==0) 
         {
            throw new BizException("ECOM025");
         }else 
         {
            if ( "Y".equals(params.get("paging")) ) 
            {
               rtnMsg.setTotalCount(evlExecStatService.searchEvlExecStatTotalCount(params));
            }      
         }
       rtnMap.put("evlExecStatList", evlExecStatList);
         rtnMsg.setRtnData(rtnMap);
                 
       return rtnMsg;
    }
    
    //평가실시현황상세 조회
    @RequestMapping("/stnd/evlExecStat/searchEvlExecDetl.ss")
    public RtnMsg<Map<String, Object>> searchEvlExecDetl(@RequestBody Map<String, Object> params) throws BizException{
       
       RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
         Map<String, Object> rtnMap = new HashMap<>();
       
         List<Map<String, Object>> evlExecDetlList = evlExecStatService.searchEvlExecDetl(params);
         
         if(evlExecDetlList.size()==0) 
         {
            throw new BizException("ECOM025");
         }
         
         rtnMap.put("evlExecDetlList", evlExecDetlList);
         rtnMsg.setRtnData(rtnMap);
                 
       return rtnMsg;
    }

    //평가실시이력 알림 전송
    @RequestMapping("/stnd/evlExecStat/saveNoti.ss")
    public RtnMsg saveNoti(@RequestBody Map<String, Object> params) throws BizException{
       
       RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
       
       evlExecStatService.saveNoti(params);
         
       return rtnMsg;
    }
}
