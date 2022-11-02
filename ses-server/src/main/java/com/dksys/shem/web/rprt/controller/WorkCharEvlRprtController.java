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
import com.dksys.shem.util.XUtil;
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
        	throw new BizException("ECOM025");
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
	public ModelAndView downloadExcel(@RequestBody Map<String, String> params) throws BizException {
	
		List<Map<String, String>> result = dao.selectList("rprt.workCharEvlRprt.excelDownLoadWorkCharRprtList", params);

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
			data.add(info.get( "srvyEnfcYy"            ));                        //시행 연도       
			data.add(info.get( "srvyNm"                ));                        //설문 명       
			data.add(String.valueOf(info.get( "srvyRd")));                        //설문 회차       
			data.add(info.get( "jobDivNm"              ));                        //직무 구분 명        
			data.add(info.get( "blngOrgNm1"            ));                        //조직정보        
			data.add(info.get( "blngOrgNm2"            ));                        //조직정보        
			data.add(info.get( "blngOrgNm3"            ));                        //조직정보        
			data.add(info.get( "empNm"                 ));                        //성명          
			data.add(info.get( "titleNm"               ));                        //직급            
			data.add(info.get( "empNo"                 ));                        //사번          
			data.add(XUtil.nvl(String.valueOf(info.get( "cnsvPer"))));            //근속 기간	   
			data.add(info.get( "sexNm"                 ));                        //성별	       
			data.add(XUtil.nvl(String.valueOf(info.get( "age"           ))));     //나이	       
			data.add(XUtil.nvl(String.valueOf(info.get( "obsrVal"           )))); //준수	       
			data.add(XUtil.nvl(String.valueOf(info.get( "habiVal"           )))); //습관	       
			data.add(XUtil.nvl(String.valueOf(info.get( "attnVal"           )))); //주의력         
			data.add(XUtil.nvl(String.valueOf(info.get( "safeKnowVal"       )))); //안전 지식       
			data.add(XUtil.nvl(String.valueOf(info.get( "safeBhvrAvgValGrad")))); //평균/등급       
			data.add(XUtil.nvl(String.valueOf(info.get( "mstkVal"           )))); //실수	       
			data.add(XUtil.nvl(String.valueOf(info.get( "ofnsVal"           )))); //위반	       
			data.add(XUtil.nvl(String.valueOf(info.get( "mtalConfVal"       )))); //심적 갈등       
			data.add(XUtil.nvl(String.valueOf(info.get( "hlthPrblVal"       )))); //건강 문제       
			data.add(XUtil.nvl(String.valueOf(info.get( "iscrBhvrAvgValGrad")))); //평균/등급       
			data.add(XUtil.nvl(String.valueOf(info.get( "brkBhvrVal"        )))); //이탈 행동	   
			data.add(XUtil.nvl(String.valueOf(info.get( "safeKnlgValGrad"   )))); //안전 소양/등급    
			data.add(XUtil.nvl(String.valueOf(info.get( "acdtExprDgrVal"    )))); //사고 경험 정도    
			dataList.add(data);
		}
		
		Map<String, Object> map = new HashMap<>();
		map.put(ExcelConstant.FILE_NAME, "excel");
		map.put(ExcelConstant.HEAD, headerList);
		map.put(ExcelConstant.BODY, dataList);
		return map;
	} 
	//원천데이터_엑셀 다운로드
	@RequestMapping("/rprt/workCharEvlRprt/searchWorkCharRprtList/rowDataExcel.ss")
	public ModelAndView downloadExcelRowData (@RequestBody Map<String, String> params) throws BizException {
	
		List<Map<String, String>> result = dao.selectList("rprt.workCharEvlRprt.excelDownLoadWorkCharRprtListRowData", params);

		return new ModelAndView("excelXlsView", getExcelMapRowData(result));
	}

	private Map<String, Object> getExcelMapRowData(List<Map<String, String>> list) {
		String[] arrHeader = {  "시행년도" 
						      , "설문명"
						      , "설문회차" 
						      , "직무구분"
						      , "소속1"                                                     
						      , "소속2"                                                     
						      , "소속3"       
						      , "이름" 
						      , "직급"
						      , "사번" 
						      , "근속년수"
						      , "성별"
						      , "나이"
						      , "준수1"    
						      , "준수2"    
						      , "준수3"    
						      , "준수4"    
						      , "준수5"    
						      , "습관6"    
						      , "습관7"    
						      , "습관8"    
						      , "습관9"    
						      , "습관10"   
						      , "습관11"   
						      , "주의력12"  
						      , "주의력13"  
						      , "주의력14"  
						      , "주의력15"  
						      , "주의력16"  
						      , "주의력17"  
						      , "안전지식18"  
						      , "안전지식19"  
						      , "안전지식20"  
						      , "안전지식21"  
						      , "안전지식22"  
						      , "안전지식23"  
						      , "실수24"   
						      , "실수25"   
						      , "실수26"   
						      , "실수27"   
						      , "실수28"   
						      , "위반29"   
						      , "위반30"   
						      , "위반31"   
						      , "위반32"   
						      , "위반33"   
						      , "심적갈등34"  
						      , "심적갈등35"  
						      , "심적갈등36"  
						      , "심적갈등37"  
						      , "심적갈등38"  
						      , "건강문제39"  
						      , "건강문제40"  
						      , "건강문제41"  
						      , "건강문제42"  
						      , "건강문제43"  
						      , "사고경험44"  
						      , "사고경험45"  
						      , "사고경험46"  
						      , "사고경험47"  
						      , "사고경험48"  
							 };
		List<String> headerList = Arrays.asList(arrHeader);

		List<List<String>> dataList = new ArrayList<List<String>>();
		List<String> data;
		
		for (Map<String, String> info : list) 
		{
			data = new ArrayList<String>();
			data.add(info.get( "srvyEnfcYy" ));                                //시행년도  
			data.add(info.get( "srvyNm"     ));                                //설문명  
			data.add(XUtil.nvl(String.valueOf(info.get("srvyRd"     ))));      //설문회차 
			data.add(info.get( "jobDivCd"   ));                                //직무구분 
			data.add(info.get( "blngOrgNm1" ));                                //소속1  
			data.add(info.get( "blngOrgNm2" ));                                //소속2  
			data.add(info.get( "blngOrgNm3" ));                                //소속3  
			data.add(info.get( "displayName"));                                //이름 
			data.add(info.get( "name"       ));                                //직급 
			data.add(info.get( "sabun"      ));                                //사번  
			data.add(XUtil.nvl(String.valueOf(info.get("cnsvPer"    ))));      //근속년수  
			data.add(info.get( "sexCd"      ));                                //성별  
			data.add(XUtil.nvl(String.valueOf(info.get("age"        ))));      //나이  
			data.add(XUtil.nvl(String.valueOf(info.get("준수1"       ))));      //준수1
			data.add(XUtil.nvl(String.valueOf(info.get("준수2"       ))));      //준수2
			data.add(XUtil.nvl(String.valueOf(info.get("준수3"       ))));      //준수3
			data.add(XUtil.nvl(String.valueOf(info.get("준수4"       ))));      //준수4
			data.add(XUtil.nvl(String.valueOf(info.get("준수5"       ))));      //준수5
			data.add(XUtil.nvl(String.valueOf(info.get("습관6"       ))));      //습관6
			data.add(XUtil.nvl(String.valueOf(info.get("습관7"       ))));      //습관7
			data.add(XUtil.nvl(String.valueOf(info.get("습관8"       ))));      //습관8 
			data.add(XUtil.nvl(String.valueOf(info.get("습관9"       ))));      //습관9
			data.add(XUtil.nvl(String.valueOf(info.get("습관10"      ))));      //습관10  
			data.add(XUtil.nvl(String.valueOf(info.get("습관11"      ))));      //습관11  
			data.add(XUtil.nvl(String.valueOf(info.get("주의력12"    ))));      //주의력12 
			data.add(XUtil.nvl(String.valueOf(info.get("주의력13"    ))));      //주의력13 
			data.add(XUtil.nvl(String.valueOf(info.get("주의력14"    ))));      //주의력14 
			data.add(XUtil.nvl(String.valueOf(info.get("주의력15"    ))));      //주의력15 
			data.add(XUtil.nvl(String.valueOf(info.get("주의력16"    ))));      //주의력16 
			data.add(XUtil.nvl(String.valueOf(info.get("주의력17"    ))));      //주의력17 
			data.add(XUtil.nvl(String.valueOf(info.get("안전지식18"   ))));      //안전지식18   
			data.add(XUtil.nvl(String.valueOf(info.get("안전지식19"   ))));      //안전지식19  
			data.add(XUtil.nvl(String.valueOf(info.get("안전지식20"   ))));      //안전지식20  
			data.add(XUtil.nvl(String.valueOf(info.get("안전지식21"   ))));      //안전지식21  
			data.add(XUtil.nvl(String.valueOf(info.get("안전지식22"   ))));      //안전지식22  
			data.add(XUtil.nvl(String.valueOf(info.get("안전지식23"   ))));      //안전지식23  
			data.add(XUtil.nvl(String.valueOf(info.get("실수24"      ))));      //실수24
			data.add(XUtil.nvl(String.valueOf(info.get("실수25"      ))));      //실수25
			data.add(XUtil.nvl(String.valueOf(info.get("실수26"      ))));      //실수26
			data.add(XUtil.nvl(String.valueOf(info.get("실수27"      ))));      //실수27
			data.add(XUtil.nvl(String.valueOf(info.get("실수28"      ))));      //실수28
			data.add(XUtil.nvl(String.valueOf(info.get("위반29"      ))));      //위반29
			data.add(XUtil.nvl(String.valueOf(info.get("위반30"      ))));      //위반30
			data.add(XUtil.nvl(String.valueOf(info.get("위반31"      ))));      //위반31
			data.add(XUtil.nvl(String.valueOf(info.get("위반32"      ))));      //위반32
			data.add(XUtil.nvl(String.valueOf(info.get("위반33"      ))));      //위반33
			data.add(XUtil.nvl(String.valueOf(info.get("심적갈등34"   ))));      //심적갈등34  
			data.add(XUtil.nvl(String.valueOf(info.get("심적갈등35"   ))));      //심적갈등35  
			data.add(XUtil.nvl(String.valueOf(info.get("심적갈등36"   ))));      //심적갈등36  
			data.add(XUtil.nvl(String.valueOf(info.get("심적갈등37"   ))));      //심적갈등37  
			data.add(XUtil.nvl(String.valueOf(info.get("심적갈등38"   ))));      //심적갈등38   
			data.add(XUtil.nvl(String.valueOf(info.get("건강문제39"   ))));      //건강문제39  
			data.add(XUtil.nvl(String.valueOf(info.get("건강문제40"   ))));      //건강문제40  
			data.add(XUtil.nvl(String.valueOf(info.get("건강문제41"   ))));      //건강문제41  
			data.add(XUtil.nvl(String.valueOf(info.get("건강문제42"   ))));      //건강문제42  
			data.add(XUtil.nvl(String.valueOf(info.get("건강문제43"   ))));      //건강문제43  
			data.add(XUtil.nvl(String.valueOf(info.get("사고경험44"   ))));      //사고경험44  
			data.add(XUtil.nvl(String.valueOf(info.get("사고경험45"   ))));      //사고경험45  
			data.add(XUtil.nvl(String.valueOf(info.get("사고경험46"   ))));      //사고경험46  
			data.add(XUtil.nvl(String.valueOf(info.get("사고경험47"   ))));      //사고경험47  
			data.add(XUtil.nvl(String.valueOf(info.get("사고경험48"   ))));      //사고경험48  
			dataList.add(data);      
		}
		
		Map<String, Object> map = new HashMap<>();
		map.put(ExcelConstant.FILE_NAME, "excel");
		map.put(ExcelConstant.HEAD, headerList);
		map.put(ExcelConstant.BODY, dataList);
		return map;
	} 
}
