package com.dongkuk.eim.web.common.controller;

import com.dongkuk.eim.api.domain.RtnMsg;
import com.dongkuk.eim.exception.BizException;
import com.dongkuk.eim.web.common.service.CommonService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class CommonController {

	private final Logger log = LogManager.getLogger(this.getClass());

	@Autowired
	private CommonService service;

	@RequestMapping("/common/getOrgTree.eim")
	public RtnMsg getOrgTree(@RequestBody Map<String, String> params) throws BizException {
		
  
		List<Map<String, String>> orgTree = service.getOrgTree(params);
		RtnMsg vo = new RtnMsg();
		vo.setRtnData(orgTree);
		return vo;
	}

	@RequestMapping("/ses/cmon/searchOrgPersonTree.eim")
	public RtnMsg searchOrgPersonTree(Map<String, String> params) throws BizException {
		List<Map<String, String>> orgTree = service.searchOrgPersonTree(params);

		RtnMsg vo = new RtnMsg();
		vo.setRtnData(orgTree);

		return vo;
	} 

	@RequestMapping("/cmon/code/searchCmonCdList.eim")
	public RtnMsg searchCmonCdList(@RequestBody Map<String, String> params) throws BizException {
		List<Map<String, String>> result = service.searchCmonCdList(params);

		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("result", result);

		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<Map<String, Object>>();
		rtnMsg.setRtnData(rtnMap);

		return rtnMsg;
	}

}
