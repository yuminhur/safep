package com.dongkuk.eim.web.esg.controller;

import com.dongkuk.eim.api.domain.RtnMsg;
import com.dongkuk.eim.exception.BizException;
import com.dongkuk.eim.web.esg.service.YearService;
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
 * ESG 지표 관리 API > 연도
 */
@RestController
@RequestMapping("/esg")
public class YearController {

	private final Logger log = LogManager.getLogger(this.getClass());

	@Autowired
	private YearService service;

	// 카테고리 목록 조회
	@RequestMapping("/getYears.eim")
	public RtnMsg<Map<String, Object>> getYears(@RequestBody Map<String, Object> params) throws BizException {
		List<Map<String, Object>> list = service.getYears(params);
		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("list", list);
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<Map<String, Object>>();
		rtnMsg.setRtnData(rtnMap);
		return rtnMsg;
	}

	// 카테고리 목록 저장
	@RequestMapping("/saveYears.eim")
	public RtnMsg<Map<String, Object>> saveYears(@RequestBody List<Map<String, Object>> params) throws BizException {
		service.saveCategories(params);
		return new RtnMsg<>();
	}

}
