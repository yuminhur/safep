package com.dksys.shem.web.rprt.controller;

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
import com.dksys.shem.web.cmon.excel.ExcelConstant;
import com.dksys.shem.web.rprt.service.WorkCharEvlRprtService;

@RestController
@RequestMapping("/ses")
public class WorkCharEvlRprtController {
	@Resource(name="sqlSessionTemplate")
    private SqlSessionTemplate dao;
	
	private final Logger log = LogManager.getLogger(this.getClass());
	
	@Autowired
	private WorkCharEvlRprtService workCharEvlRprtService;
	
	//안전특성평가 리포트 조회
	@RequestMapping("/rprt/workCharEvlRprt/searchWorkCharRprtList.ss")
	public RtnMsg<Map<String, Object>> searchWorkCharRprtList(@RequestBody Map<String, Object> params) throws BizException{
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
        Map<String, Object> rtnMap = new HashMap<>();
		
        List<Map<String, Object>> workCharRprtList = workCharEvlRprtService.searchWorkCharRprtList(params);
        
        if(workCharRprtList.size()==0) 
        {
        	throw new BizException("ECOM028");
        }else 
        {
	        if ( "Y".equals(params.get("paging")) ) 
	        {
	        	rtnMsg.setTotalCount(workCharEvlRprtService.searchWorkCharRprtTotalCount(params));
	        }		
        }
		rtnMap.put("workCharRprtList", workCharRprtList);
        rtnMsg.setRtnData(rtnMap);
                
		return rtnMsg;
	}
	//엑셀 다운로드
	@RequestMapping("/rprt/workCharEvlRprt/searchWorkCharRprtList/excel.ss")
	public ModelAndView downloadExcel(Map<String, String> params) throws BizException {
	
		params.put("paging", "N");
		List<Map<String, String>> result = dao.selectList("rprt.workCharEvlRprt.searchWorkCharRprtList", params);

		return new ModelAndView("excelXlsView", getExcelMap(result));
	}

	private Map<String, Object> getExcelMap(List<Map<String, String>> list) {
		String[] arrHeader = {   "시행 연도"        
							   , "설문 명"      
							   , "실(공장)"       
							   , "담당"           
							   , "팀"             
							   , "소속(파트)"     
							   , "성명"           
							   , "사번"           
							   , "직무 구분"      
							   , "근속 기간"	    
							   , "준수"	        
							   , "습관"	        
							   , "주의력"         
							   , "안전 지식"      
							   , "평균/등급"      
							   , "실수"	        
							   , "위반"	        
							   , "심적 갈등"      
							   , "건강 문제"      
							   , "평균/등급"      
							   , "이탈 행동"	    
							   , "안전 소양/등급" 
							   , "사고 경험 정도"
							 };
		List<String> headerList = Arrays.asList(arrHeader);

		List<List<String>> dataList = new ArrayList<List<String>>();
		List<String> data;

		for (Map<String, String> info : list) 
		{
			data = new ArrayList<String>();
			data.add(info.get( "srvyEnfcYy"        ));
			data.add(info.get( "srvyNm"            ));
			data.add(info.get( "upprOrgId1"        ));
			data.add(info.get( "upprOrgId2"        ));
			data.add(info.get( "upprOrgId3"        ));
			data.add(info.get( "orgId"             ));
			data.add(info.get( "empNm"             ));
			data.add(info.get( "empNo"             ));
			data.add(info.get( "jobDivCd"          ));
			data.add(String.valueOf(info.get( "cnsvPer"           )));
			data.add(String.valueOf(info.get( "obsrVal"           )));
			data.add(String.valueOf(info.get( "habiVal"           )));
			data.add(String.valueOf(info.get( "attnVal"           )));
			data.add(String.valueOf(info.get( "safeKnowVal"       )));
			data.add(String.valueOf(info.get( "safeBhvrAvgValGrad")));
			data.add(String.valueOf(info.get( "mstkVal"           )));
			data.add(String.valueOf(info.get( "ofnsVal"           )));
			data.add(String.valueOf(info.get( "mtalConfVal"       )));
			data.add(String.valueOf(info.get( "hlthPrblVal"       )));
			data.add(String.valueOf(info.get( "iscrBhvrAvgValGrad")));
			data.add(String.valueOf(info.get( "brkBhvrVal"        )));
			data.add(String.valueOf(info.get( "safeKnlgValGrad"   )));
			data.add(String.valueOf(info.get( "acdtExprDgrVal"    )));
			dataList.add(data);
		}

		Map<String, Object> map = new HashMap<>();
		map.put(ExcelConstant.FILE_NAME, "excel");
		map.put(ExcelConstant.HEAD, headerList);
		map.put(ExcelConstant.BODY, dataList);
		return map;
	}
}
