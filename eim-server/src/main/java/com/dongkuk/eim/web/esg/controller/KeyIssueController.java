package com.dongkuk.eim.web.esg.controller;

import com.dongkuk.eim.api.domain.RtnMsg;
import com.dongkuk.eim.exception.BizException;
import com.dongkuk.eim.web.esg.service.CategoryService;
import com.dongkuk.eim.web.esg.service.KeyIssueService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * ESG 지표 관리 API > 키 이슈
 */
@RestController
@RequestMapping("/esg")
public class KeyIssueController {

	private final Logger log = LogManager.getLogger(this.getClass());

	@Autowired
	private KeyIssueService service;

	// 키 이슈 > 목록 조회
	@RequestMapping("/getKeyIssues.eim")
	public RtnMsg<Map<String, Object>> getKeyIssues(@RequestBody Map<String, Object> params) throws BizException {
		List<Map<String, Object>> list = service.getKeyIssues(params);

		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("list", list);

		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<Map<String, Object>>();
		rtnMsg.setRtnData(rtnMap);

		return rtnMsg;
	}

	// 키 이슈 > 목록 저장
	@RequestMapping("/saveKeyIssues.eim")
	public RtnMsg<Map<String, Object>> saveKeyIssues(@RequestBody List<Map<String, Object>> params) throws BizException {
		service.saveKeyIssues(params);
		return new RtnMsg<>();
	}
	
	
	// 카테고리 체크
	@RequestMapping("/checkCategories.eim")
	public RtnMsg<Map<String, Object>> checkCategories(@RequestBody Map<String, Object> params) throws BizException {
		List<Map<String, Object>> list = service.checkCategories(params);

		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("list", list);

		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<Map<String, Object>>();
		rtnMsg.setRtnData(rtnMap);

		return rtnMsg;
	}
	
	
	
	// 인덱스 체크
	@RequestMapping("/checkKeyIssues.eim")
	public RtnMsg<Map<String, Object>> checkKeyIssues(@RequestBody Map<String, Object> params) throws BizException {
		List<Map<String, Object>> list = service.checkKeyIssues(params);

		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("list", list);

		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<Map<String, Object>>();
		rtnMsg.setRtnData(rtnMap);

		return rtnMsg;
	}
	

}
