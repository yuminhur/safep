package com.dksys.shem.web.stnd.controller;

import java.util.ArrayList;
import java.util.Arrays;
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
import org.springframework.web.servlet.ModelAndView;

import com.dksys.shem.api.domain.RtnMsg;
import com.dksys.shem.exception.BizException;
import com.dksys.shem.util.XUtil;
import com.dksys.shem.web.cmon.excel.ExcelConstant;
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
    
    //엑셀 다운로드
  	@RequestMapping("/stnd/evlExecStat/evlExecStatExcelDownload/excel.ss")
  	public ModelAndView downloadExcel(@RequestBody Map<String, String> params) throws BizException {
  	
  		//log.debug("params얌"+params);
  		
  		String stat = params.get("stat");
  		List<Map<String, String>> result = "stat".equals(stat)? dao.selectList("stnd.evlExecStat.excelDownLoadEvlStatExecStatList", params) : dao.selectList("stnd.evlExecStat.excelDownLoadEvlTrgtExecStatList", params) ;

  		return new ModelAndView("excelXlsView", "stat".equals(stat)? getExcelMap(result) : getTrgtExcelMap(result) );
  	}
  	private Map<String, Object> getExcelMap(List<Map<String, String>> list) {
  		String[] arrHeader = {  
  							   //지주사전환.sujeong
  								"지주사 분류"
  							   , "설문 명"            
				   			   , "설문 기한"   
  							   //, "남은 일자"         
  							   , "대상"    
  							   , "전체"   
  							   , "실시자"       
  							   , "미실시자"       
  							   , "참여율(%)"       
  							   , "알림유형"                 
  							   , "전송 일시"          
  							   , "전송자"	    
  							 };
  		List<String> headerList = Arrays.asList(arrHeader);

  		List<List<String>> dataList = new ArrayList<List<String>>();
  		List<String> data;

  		for (Map<String, String> info : list) 	
  		{
  			data = new ArrayList<String>();
  			//지주사전환.sujeong
  			data.add(info.get("comOrgNm"));                          //지주사 명
  			data.add(info.get("srvyNm"));                          //설문 명       
  			data.add(XUtil.changeDate(String.valueOf(info.get("srvyPerTo")),10));       //설문 기한      
  			//data.add(String.valueOf(info.get("remdProd")));        //남은 일자      
  			data.add(info.get("workAreaNm"));                      //대상
  			data.add(String.valueOf(info.get("trgtUserCnt")));      //전체      
  			data.add(String.valueOf(info.get("cplUserCnt")));      //실시자        
  			data.add(String.valueOf(info.get("incplUserCnt")));    //미실시자        
  			data.add(XUtil.nvl(String.valueOf(info.get("cplPer"))));          //참여율        
  			data.add(info.get("notiTypeCdNm"));                    //알림유형          
  			data.add(XUtil.nvl(String.valueOf(info.get( "sendDt"))));         //전송일시           
  			data.add(info.get("sendUserId"));                      //전송자         
  			dataList.add(data);
  		}
  		
  		Map<String, Object> map = new HashMap<>();
  		map.put(ExcelConstant.FILE_NAME, "excel");
  		map.put(ExcelConstant.HEAD, headerList);
  		map.put(ExcelConstant.BODY, dataList);
  		return map;
  	} 
  	
  	private Map<String, Object> getTrgtExcelMap(List<Map<String, String>> list) {
		String[] arrHeader = { 
								//지주사전환.sujeong
								"지주사 분류"
							   , "시행 연도"    
							   , "설문 명"  
							   , "설문 회차" 
							   , "직무 구분" 
							   , "조직정보"  
							   , "조직정보"
							   , "조직정보"
							   , "성명"
							   , "직급"
							   , "사번"  
							   , "근속 기간(년)"
							   , "성별"
							   , "나이"
  							   , "실시/미실시"  
  							 };
  		List<String> headerList = Arrays.asList(arrHeader);

  		List<List<String>> dataList = new ArrayList<List<String>>();
  		List<String> data;

  		for (Map<String, String> info : list) 	
  		{
  			data = new ArrayList<String>();
  			//지주사전환.sujeong
  			data.add(info.get("comOrgNm"));                          //지주사 명
			data.add(info.get("srvyEnfcYy"));
			data.add(info.get("srvyNm"));
			data.add(XUtil.nvl(String.valueOf(info.get("srvyRd"))));
			data.add(info.get("jobDivNm"));
			data.add(info.get("blngOrgNm1"));
			data.add(info.get("blngOrgNm2"));
			data.add(info.get("blngOrgNm3"));
			data.add(info.get("empNm"));
			data.add(info.get("titleNm"));
			data.add(info.get("empNo"));
			data.add(XUtil.nvl(String.valueOf(info.get("cnsvPer"))));
			data.add(info.get("sexNm"));
			data.add(XUtil.nvl(String.valueOf(info.get("age"))));          
  			data.add(info.get("srvyPrcsStatCdNm"));
  			dataList.add(data);
  		}
  		
  		Map<String, Object> map = new HashMap<>();
  		map.put(ExcelConstant.FILE_NAME, "excel");
  		map.put(ExcelConstant.HEAD, headerList);
  		map.put(ExcelConstant.BODY, dataList);
  		return map;
  	} 
}
