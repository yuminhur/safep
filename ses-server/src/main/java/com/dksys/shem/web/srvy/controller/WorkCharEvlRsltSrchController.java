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
import com.dksys.shem.util.XUtil;
import com.dksys.shem.web.cmon.excel.ExcelConstant;
import com.dksys.shem.web.srvy.service.WorkCharEvlRsltSrchService;

@RestController
public class WorkCharEvlRsltSrchController
{
	private final Logger log = LogManager.getLogger(this.getClass());
	
	@Autowired
	private WorkCharEvlRsltSrchService workCharEvlRsltSrchService;

	@Resource(name="sqlSessionTemplate")
	private SqlSessionTemplate dao;
	
	// 근로자_특성_평가_결과 조회
	@RequestMapping("/ses/srvy/workCharEvlRsltSrch/searchWorkCharEvlRslt.ss")
	public RtnMsg<Map<String, Object>> searchWorkCharEvlRslt(@RequestBody Map<String, Object> params) throws BizException
	{		
		List<Map<String, Object>> rsltDataList = workCharEvlRsltSrchService.searchWorkCharEvlRslt(params);
		
		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("rsltDataList", rsltDataList);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<Map<String, Object>>();		
		rtnMsg.setRtnData(rtnMap);
				
		if ( "Y".equals(params.get("paging")) ) {
			rtnMsg.setTotalCount(workCharEvlRsltSrchService.searchWorkCharEvlRsltTotalCount(params));
        }
		
		return rtnMsg;
	}
	
	// 근로자_특성_평가_결과 조건 리스트 조회
	@RequestMapping("/ses/srvy/workCharEvlRsltSrch/searchCdList.ss")
	public RtnMsg<Map<String, Object>> searchCdList(@RequestBody Map<String, Object> params) throws BizException
	{
		// 근로자_특성_평가_결과 조건 리스트 조회 :: 설문명 
		List<Map<String, Object>> srvyNmList = workCharEvlRsltSrchService.searchSrvyNmList(params);
		// 근로자_특성_평가_결과 조건 리스트 조회 :: 시행연도
		List<Map<String, Object>> srvyEnfcYyList = workCharEvlRsltSrchService.searchSrvyEnfcYyList(params);
		
		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("srvyNmList", srvyNmList);
		rtnMap.put("srvyEnfcYyList", srvyEnfcYyList);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		rtnMsg.setRtnData(rtnMap);
		
		return rtnMsg;
	}

	// 근로자_특성_평가_결과 재평가
	@RequestMapping("/ses/srvy/workCharEvlRsltSrch/saveSrvyRetry.ss")
	public void saveSrvyRetry(@RequestBody Map<String, Object> params) throws BizException
	{
		log.info("jcw logic :: 근로자_특성_평가_결과 재평가 params :: {}", params);
		
		workCharEvlRsltSrchService.saveSrvyRetry(params);
		
	}
	
	// jcw test logic :: 근로자_특성_평가_결과 저장
	@RequestMapping("/ses/srvy/saveWorkCharEvlRsltTest.ss")
	public void saveWorkCharEvlRsltTest (@RequestBody Map<String, Object> params) throws BizException
	{
		log.info("jcw test logic :: 근로자_특성_평가_결과 저장 params :: {}", params);
		
		String srvyNo		= String.valueOf(params.get("srvyNo"));
		String srvyRd		= String.valueOf(params.get("srvyRd"));
		String trgtUserId	= String.valueOf(params.get("trgtUserId"));
		String sexCd		= String.valueOf(params.get("sexCd"));
		
		String comOrgId		= String.valueOf(params.get("comOrgId"));
		 
		
		workCharEvlRsltSrchService.saveWorkCharEvlRslt(srvyNo, srvyRd, trgtUserId, sexCd, comOrgId);
	} 
	
	// 근로자_특성_평가_결과 excelDownload
	@RequestMapping("/ses/srvy/workCharEvlRsltSrch/excel.ss")
	public ModelAndView downloadExcel(@RequestBody Map<String, Object> params) throws BizException
	{
		
		log.info("jcw logic :: 근로자_특성_평가_결과 엑셀 params :: {}", params);
		
		params.put("paging", "N");
		List<Map<String, String>> result = dao.selectList("srvy.workCharEvlRsltSrch.excel", params);
		
		return new ModelAndView("excelXlsView", getExcelMap(result));
	}	
	
	private Map<String, Object> getExcelMap(List<Map<String, String>> list) 
	{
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
							   , "근속 기간(년)"
							   , "성별"
							   , "나이"
							   , "안전행동평균"
							   , "안전행동수준"	
							   , "불안전행동평균"
							   , "불안전행동수준"
							   , "안전소양합계"
							   , "안전소양수준"
							 };
		List<String> headerList = Arrays.asList(arrHeader);

		List<List<String>> dataList = new ArrayList<List<String>>();
		List<String> data;

		for (Map<String, String> info : list) 
		{
			data = new ArrayList<String>();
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
			data.add(XUtil.nvl(String.valueOf(info.get("safeBhvrAvgVal"))));
			data.add(info.get("safeBhvrAvgGrad"));
			data.add(XUtil.nvl(String.valueOf(info.get("iscrBhvrAvgVal"))));
			data.add(info.get("iscrBhvrAvgGrad"));
			data.add(XUtil.nvl(String.valueOf(info.get("safeKnlgVal"))));
			data.add(info.get("safeKnlgGrad"));
			dataList.add(data);
		}

		Map<String, Object> map = new HashMap<>();
		map.put(ExcelConstant.FILE_NAME, "excel");
		map.put(ExcelConstant.HEAD, headerList);
		map.put(ExcelConstant.BODY, dataList);
		return map;
	}
	
}

