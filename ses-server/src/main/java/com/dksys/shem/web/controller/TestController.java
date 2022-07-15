package com.dksys.shem.web.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dksys.shem.api.domain.RtnMsg;
import com.dksys.shem.web.service.TestService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
public class TestController
{
	@Autowired
	private TestService testService;
	
	@RequestMapping("/test/dbsearch.ab")
	public RtnMsg search()
	{
		log.debug("test/dbsearch debug");
		log.info("test/dbsearch info");
		log.warn("test/dbsearch warn");
		log.error("test/dbsearch error");
		RtnMsg vo = new RtnMsg();
		Map<String, Object> rtnMap = new HashMap<String, Object>();
		
		List<Map<String, String>> result = testService.search();

		log.debug(result.toString());
		
		rtnMap.put("result", result);
		vo.setRtnData(rtnMap);

		return vo;
	}
}
