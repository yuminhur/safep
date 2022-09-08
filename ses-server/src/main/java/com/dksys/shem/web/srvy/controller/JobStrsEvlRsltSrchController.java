package com.dksys.shem.web.srvy.controller;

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
import com.dksys.shem.web.srvy.service.JobStrsEvlRsltSrchService;

@RestController
public class JobStrsEvlRsltSrchController
{
	private final Logger log = LogManager.getLogger(this.getClass());
	
	@Autowired
	private JobStrsEvlRsltSrchService jobStrsEvlRsltSrchService;
	
	@Resource(name="sqlSessionTemplate")
	private SqlSessionTemplate dao;
	
	// 직무_스트레스_평가_결과 조회
	@RequestMapping("/ses/srvy/jobStrsEvlRsltSrch/searchJobStrsEvlRslt.ss")
	public RtnMsg<Map<String, Object>> searchJobStrsEvlRslt(@RequestBody Map<String, Object> params) throws BizException
	{		
		List<Map<String, Object>> rsltDataList = jobStrsEvlRsltSrchService.searchJobStrsEvlRslt(params);
		
		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("rsltDataList", rsltDataList);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<Map<String, Object>>();		
		rtnMsg.setRtnData(rtnMap);
				
		if ( "Y".equals(params.get("paging")) ) {
			rtnMsg.setTotalCount(jobStrsEvlRsltSrchService.searchJobStrsEvlRsltTotalCount(params));
        }
		
		return rtnMsg;
	}
	
	// 직무_스트레스_평가_결과 조건 리스트 조회
	@RequestMapping("/ses/srvy/jobStrsEvlRsltSrch/searchCdList.ss")
	public RtnMsg<Map<String, Object>> searchCdList() throws BizException
	{
		// 직무_스트레스_평가_결과 조건 리스트 조회 :: 설문명
		List<Map<String, Object>> srvyNmList = jobStrsEvlRsltSrchService.searchSrvyNmList();
		// 직무_스트레스_평가_결과 조건 리스트 조회 :: 시행연도
		List<Map<String, Object>> srvyEnfcYyList = jobStrsEvlRsltSrchService.searchSrvyEnfcYyList();
		
		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("srvyNmList", srvyNmList);
		rtnMap.put("srvyEnfcYyList", srvyEnfcYyList);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		rtnMsg.setRtnData(rtnMap);
		
		return rtnMsg;
	}

	// 직무_스트레스_평가_결과 재평가
	@RequestMapping("/ses/srvy/jobStrsEvlRsltSrch/saveSrvyRetry.ss")
	public void saveSrvyRetry(@RequestBody Map<String, Object> params) throws BizException
	{
		log.info("jcw logic :: 직무_스트레스_평가_결과 재평가 params :: {}", params);
		
		jobStrsEvlRsltSrchService.saveSrvyRetry(params);
		
	}
	
	// 직무_스트레스_평가_결과 excelDownload
	@RequestMapping("/ses/srvy/jobStrsEvlRsltSrch/excel.ss")
	public ModelAndView downloadExcel(@RequestBody Map<String, Object> params) throws BizException
	{
		
		log.info("jcw logic :: 직무_스트레스_평가_결과 엑셀 params :: {}", params);
		
		params.put("paging", "N");
		List<Map<String, String>> result = dao.selectList("srvy.jobStrsEvlRsltSrch.excel", params);
		
		return new ModelAndView("excelXlsView", getExcelMap(result));
	}	
	
	private Map<String, Object> getExcelMap(List<Map<String, String>> list) {
		String[] arrHeader = {   "시행 연도"    
							   , "설문 명"  
							   , "설문 회차" 
							   , "직무 구분" 
							   , "조직정보1" // jcw :: 임시 세팅   
							   , "조직정보2" // jcw :: 임시 세팅      
							   , "조직정보3" // jcw :: 임시 세팅
							   , "성명"
							   , "직급"
							   , "사번"  
							   , "근속 기간(년)"
							   , "성별"
							   , "나이"
							   , "점수"
							   , "참고치"	
							   , "결과"
							 };
		List<String> headerList = Arrays.asList(arrHeader);

		List<List<String>> dataList = new ArrayList<List<String>>();
		List<String> data;

		for (Map<String, String> info : list) 
		{
			data = new ArrayList<String>();
			data.add(String.valueOf(info.get( "srvyEnfcYy"	)));
			data.add(info.get( "srvyNm"            			));
			data.add(String.valueOf(info.get( "srvyRd"  	)));
			data.add(info.get( "jobDivNm"          			));
			data.add(info.get( "upprOrgId1"        			));
			data.add(info.get( "upprOrgId2"        			));
			data.add(info.get( "upprOrgId3"        			));
			data.add(info.get( "empNm"             			));
			data.add(info.get( "titleNm"           			));
			data.add(String.valueOf(info.get( "empNo"   	)));
			data.add(String.valueOf(info.get( "cnsvPer" 	)));
			data.add(info.get( "sexCd"             			));
			data.add(String.valueOf(info.get( "age"     	)));
			data.add(String.valueOf(info.get( "avgVal"  	)));
			data.add(info.get( "refVal"  					));
			data.add(String.valueOf(info.get( "rsltStr" 	)));
			dataList.add(data);
		}

		Map<String, Object> map = new HashMap<>();
		map.put(ExcelConstant.FILE_NAME, "excel");
		map.put(ExcelConstant.HEAD, headerList);
		map.put(ExcelConstant.BODY, dataList);
		return map;
	}
	
	// jcw test logic :: 직무_스트레스_평가_결과 저장용 데이터 조회
	@RequestMapping("/ses/srvy/jobStrsEvlAnal/searchJobStrsEvlRsltTdo.ss")
	public RtnMsg<Map<String, Object>> searchJobStrsEvlRsltTdo (@RequestBody Map<String, Object> params) throws BizException
	{
		log.info("jcw test logic :: 직무_스트레스_평가_결과 저장 params :: {}", params);
		
		String srvyNo		= String.valueOf(params.get("srvyNo"));
		String srvyRd		= String.valueOf(params.get("srvyRd"));
		String trgtUserId	= String.valueOf(params.get("trgtUserId"));
		String sexCd		= String.valueOf(params.get("sexCd"));
		
		Map<String, Object> result = jobStrsEvlRsltSrchService.searchJobStrsEvlRsltTdo(srvyNo, srvyRd, trgtUserId, sexCd);
		
		Map<String, Object> rtnMap = new HashMap<>();
		
		rtnMap.put("result", result);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();		
		rtnMsg.setRtnData(rtnMap);
		
		return rtnMsg;
	}
	
	// jcw test logic :: 직무_스트레스_평가_결과 저장
	@RequestMapping("/ses/srvy/jobStrsEvlAnal/saveJobStrsEvlRsltTest.ss")
	public void saveJobStrsEvlRsltTest (@RequestBody Map<String, Object> params) throws BizException
	{
		log.info("jcw test logic :: 직무_스트레스_평가_결과 저장 params :: {}", params);
		
		String srvyNo		= String.valueOf(params.get("srvyNo"));
		String srvyRd		= String.valueOf(params.get("srvyRd"));
		String trgtUserId	= String.valueOf(params.get("trgtUserId"));
		String sexCd		= String.valueOf(params.get("sexCd"));
		
		jobStrsEvlRsltSrchService.saveJobStrsEvlRslt(srvyNo, srvyRd, trgtUserId, sexCd);
	}
	
}

