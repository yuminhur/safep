package com.dongkuk.eim.web.esg.controller;

import com.dongkuk.eim.api.domain.RtnMsg;
import com.dongkuk.eim.exception.BizException;
import com.dongkuk.eim.web.esg.service.IndexService;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * ESG 지표 관리 API > 인덱스
 */
@Log4j2
@RestController
@RequestMapping("/esg")
public class IndexController {

	@Autowired
	private IndexService service;

	// 인덱스 > 목록 조회
	@RequestMapping("/getIndexList.eim")
	public RtnMsg<Map<String, Object>> getIndexList(@RequestBody Map<String, Object> param) throws BizException {
		List<Map<String, Object>> list = service.getIndexList(param);
		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("list", list);

		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		rtnMsg.setRtnData(rtnMap);
		return rtnMsg;
	}

	// 인덱스 > 목록 저장
	@RequestMapping("/saveIndexList.eim")
	public RtnMsg<Map<String, Object>> saveIndexList(@RequestBody Map<String, Object> param) throws BizException {
		Map<String, Object> rtnMap = new HashMap<>();

		this.service.saveIndexList(param);

		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		rtnMsg.setRtnData(rtnMap);
		return rtnMsg;
	}

	// 인덱스별 데이터 관리 > 연도별 데이터 조회
	@RequestMapping("/getIndexYears.eim")
	public RtnMsg<Map<String, Object>> getIndexYears(@RequestBody Map<String, Object> param) throws BizException {
		List<Map<String, Object>> list = service.getIndexYears(param);
		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("list", list);

		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		rtnMsg.setRtnData(rtnMap);
		return rtnMsg;
	}

	// 인덱스별 데이터 관리 > 목록 저장
	@RequestMapping("/saveIndexData.eim")
	public RtnMsg<Map<String, Object>> saveIndexData(@RequestBody Map<String, Object> param) throws BizException {
		Map<String, Object> rtnMap = new HashMap<>();

		service.saveIndexData((List<Map<String, Object>>) param.get("list"), (List<String>) param.get("years"));

		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		rtnMsg.setRtnData(rtnMap);
		return rtnMsg; 
	}
	

	// 인덱스별 데이터 관리 > 월별 저장.sujeong
	@RequestMapping("/saveIndexMonthData.eim")
	public RtnMsg<Map<String, Object>> saveIndexMonthData(@RequestBody Map<String, Object> param) throws BizException {
		Map<String, Object> rtnMap = new HashMap<>();
 			
		service.saveIndexMonthData((List<Map<String, Object>>) param.get("list"));

		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		rtnMsg.setRtnData(rtnMap);
		return rtnMsg;
	} 
	
	// 인덱스별 데이터 관리 > 월별 데이터 가져오기.sujeong
	@RequestMapping("/getMonthDataList.eim")  
	public RtnMsg<Map<String, Object>> getMonthDataList(@RequestBody Map<String, Object> param) throws BizException {
		
		Map<String, Object> rtnMap = new HashMap<>();
		List<Map<String, Object>> list = service.getMonthDataList(param);
 		rtnMap.put("list", list); 
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		rtnMsg.setRtnData(rtnMap);
		return rtnMsg;
	}
 

	// 인덱스별 데이터 관리 > 연도별 데이터 조회
	@RequestMapping("/getManagerIdByUserId.eim")
	public RtnMsg<Map<String, Object>> getManagerIdByUserId(@RequestBody Map<String, Object> param) throws BizException {
		String managerId = this.service.getManagerIdByUserId(param);
		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("managerId", managerId);

		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		rtnMsg.setRtnData(rtnMap);
		return rtnMsg;
	}

	// 인덱스별 데이터 관리 > 결재 목록 저장
	@RequestMapping("/saveApprovalData.eim")
	public RtnMsg<Map<String, Object>> saveApprovalData(@RequestBody Map<String, Object> param) throws BizException {
		Map<String, Object> rtnMap = new HashMap<>();

		List<String> years = (List<String>) param.get("years");
		List<Map<String, Object>> approvalList = (List<Map<String, Object>>) param.get("approvalList");

		this.service.saveApprovalData(years, approvalList);

		rtnMap.put("approvalList", approvalList);

		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>(); 
		rtnMsg.setRtnData(rtnMap);
		return rtnMsg;
	}
 
	// 인덱스별 데이터 관리 > 결재 완료 처리
	@RequestMapping("/api/public/completeApprovalData.eim")
	public RtnMsg<Map<String, Object>> completeApprovalData(@RequestBody Map<String, Object> param) throws BizException {
		Map<String, Object> rtnMap = new HashMap<>();
		this.service.completeApprovalData(param);
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		rtnMsg.setRtnData(rtnMap);
		return rtnMsg;
	}

	//연도별 sap 지표
	@RequestMapping("/getSapinfoData.eim")
	public List<Map<String, Object>> getSapinfoData(@RequestBody Map<String, Object> param) throws BizException {
		List<Map<String, Object>> resultTable = null;
 		//String years = (String) param.get("years");
 		resultTable = service.getSapinfoData(param);
 	 
		return resultTable;
	}

}
