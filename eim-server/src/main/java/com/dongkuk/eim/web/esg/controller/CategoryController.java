package com.dongkuk.eim.web.esg.controller;

import com.dongkuk.eim.api.domain.RtnMsg;
import com.dongkuk.eim.exception.BizException;
import com.dongkuk.eim.web.esg.service.CategoryService;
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
 * ESG 지표 관리 API
 */
@RestController
@RequestMapping("/esg")
public class CategoryController {

	private final Logger log = LogManager.getLogger(this.getClass());

	@Autowired
	private CategoryService service;

	// 카테고리 목록 조회
	@RequestMapping(value = {"/getCategories.eim", "/api/public/getCategories.eim"})
	public RtnMsg<Map<String, Object>> getCategories(@RequestBody Map<String, Object> params) throws BizException {
		List<Map<String, Object>> list = service.getCategories(params);

		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("list", list);

		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<Map<String, Object>>();
		rtnMsg.setRtnData(rtnMap);

		return rtnMsg;
	}

	// 카테고리 목록 저장
	@RequestMapping("/saveCategories.eim")
	public RtnMsg<Map<String, Object>> saveCategories(@RequestBody List<Map<String, Object>> params) throws BizException {
		service.saveCategories(params);
		return new RtnMsg<>();
	}
	
	
	
	

}
