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
import com.dksys.shem.util.GEUtil;
import com.dksys.shem.util.XUtil;
import com.dksys.shem.web.cmon.excel.ExcelConstant;
import com.dksys.shem.web.rprt.service.JobStrsEvlRprtService;

@RestController
@RequestMapping("/ses")
public class JobStrsEvlRprtController {
	@Resource(name="sqlSessionTemplate")
    private SqlSessionTemplate dao;

	private final Logger log = LogManager.getLogger(this.getClass());
	
	@Autowired
	private JobStrsEvlRprtService jobStrsEvlRprtService;
	
	//직무스트레스평가 리포트 조회
	@RequestMapping("/rprt/jobStrsEvlRprt/searchJobStrsRprtList.ss")
	public RtnMsg<Map<String, Object>> searchJobStrsRprtList(@RequestBody Map<String, Object> params) throws BizException{
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
        Map<String, Object> rtnMap = new HashMap<>();
		
        List<Map<String, Object>> jobStrsRprtList = jobStrsEvlRprtService.searchJobStrsRprtList(params);
        
        if(jobStrsRprtList.size()==0) 
        {
			throw new BizException("ECOM028");
        	
        }else
        {
	        if ( "Y".equals(params.get("paging")) ) 
	        {
	        	rtnMsg.setTotalCount(jobStrsEvlRprtService.searchJobStrsRprtTotalCount(params));
	        }
        }
                
		rtnMap.put("jobStrsRprtList", jobStrsRprtList);
        rtnMsg.setRtnData(rtnMap);
                
		return rtnMsg;
	}
	//엑셀 다운로드
	@RequestMapping("/rprt/jobStrsEvlRprt/searchJobStrsRprtList/excel.ss")
	public ModelAndView downloadExcel(@RequestBody Map<String, String> params) throws BizException {
	
		List<Map<String, String>> result = dao.selectList("rprt.jobStrsEvlRprt.excelDownLoadJobStrsRprtList", params);

		return new ModelAndView("excelXlsView", getExcelMap(result));
	}

	private Map<String, Object> getExcelMap(List<Map<String, String>> list) {
		String[] arrHeader = {   "시행 연도"        
							   , "설문 명"      
							   , "설문 회차"         
							   , "직무 구분"   
							   , "조직정보"       
							   , "조직정보"       
							   , "조직정보"       
							   , "성명"     
							   , "직급"                 
							   , "사번"          
							   , "근속 기간"	    
							   , "성별"	    
							   , "나이"	   
							   , "물리 환경"	
							   , "직무 요구"	
							   , "직무 자율"	
							   , "관계 갈등"	
							   , "직무 불안정"
							   , "보상 부적절"
							   , "조직 체계"	
							   , "직장 문화"
							 };
		List<String> headerList = Arrays.asList(arrHeader);

		List<List<String>> dataList = new ArrayList<List<String>>();
		List<String> data;

		for (Map<String, String> info : list) 
		{
			data = new ArrayList<String>();
			data.add(info.get( "srvyEnfcYy"            ));                   //시행 연도       
			data.add(info.get( "srvyNm"                ));                   //설문 명       
			data.add(String.valueOf(info.get( "srvyRd")));                   //설문 회차       
			data.add(info.get( "jobDivNm"              ));                   //직무 구분 명        
			data.add(info.get( "blngOrgNm1"            ));                   //조직정보        
			data.add(info.get( "blngOrgNm2"            ));                   //조직정보        
			data.add(info.get( "blngOrgNm3"            ));                   //조직정보        
			data.add(info.get( "empNm"                 ));                   //성명          
			data.add(info.get( "titleNm"               ));                   //직급            
			data.add(info.get( "empNo"                 ));                   //사번          
			data.add(XUtil.nvl(String.valueOf(info.get( "cnsvPer"))));       //근속 기간	   
			data.add(info.get( "sexNm"                 ));                   //성별	       
			data.add(XUtil.nvl(String.valueOf(info.get( "age" ))));          //나이	      
			data.add(XUtil.nvl(String.valueOf(info.get( "phclEvmtVal"  )))); //물리 환경"	
			data.add(XUtil.nvl(String.valueOf(info.get( "jobRqstVal"   )))); //직무 요구"	
			data.add(XUtil.nvl(String.valueOf(info.get( "jobUserperVal")))); //직무 자율"	
			data.add(XUtil.nvl(String.valueOf(info.get( "relConfVal"   )))); //관계 갈등"	
			data.add(XUtil.nvl(String.valueOf(info.get( "jobUstbVal"   )))); //직무 불안정" 
			data.add(XUtil.nvl(String.valueOf(info.get( "cmpsIaptVal"  )))); //보상 부적절" 
			data.add(XUtil.nvl(String.valueOf(info.get( "grpSysVal"    )))); //조직 체계"	
			data.add(XUtil.nvl(String.valueOf(info.get( "jobCltrVal"   )))); //직장 문화"  
			dataList.add(data);
		}

		Map<String, Object> map = new HashMap<>();
		map.put(ExcelConstant.FILE_NAME, "excel");
		map.put(ExcelConstant.HEAD, headerList);
		map.put(ExcelConstant.BODY, dataList);
		return map;
	}
}
