package com.dongkuk.eim.web.common.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.dongkuk.eim.api.domain.RtnMsg;
import com.dongkuk.eim.exception.BizException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dongkuk.eim.web.common.service.CmonService;

@RestController
@RequestMapping("/eim")
public class CmonController {
	private final Logger log = LogManager.getLogger(this.getClass());

	@Autowired
	private CmonService cmonService;

	@RequestMapping("/ses/cmon/searchOrgTree.eim")
	public RtnMsg searchOrgTree(Map<String, String> params) throws BizException {
		List<Map<String, String>> orgTree = cmonService.searchOrgTree(params);

		RtnMsg vo = new RtnMsg();
		vo.setRtnData(orgTree);

		return vo;
	}

	@RequestMapping("/ses/cmon/searchOrgPersonTree.eim")
	public RtnMsg searchOrgPersonTree(Map<String, String> params) throws BizException {
		List<Map<String, String>> orgTree = cmonService.searchOrgPersonTree(params);

		RtnMsg vo = new RtnMsg();
		vo.setRtnData(orgTree);

		return vo;
	}

	@RequestMapping("/cmon/code/searchCmonCdList.eim")
	public RtnMsg searchCmonCdList(@RequestBody Map<String, String> params) throws BizException {
		List<Map<String, String>> result = cmonService.searchCmonCdList(params);

		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("result", result);

		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<Map<String, Object>>();
		rtnMsg.setRtnData(rtnMap);

		return rtnMsg;
	}

}
