package com.dongkuk.eim.web.stnd.controller;

import com.dongkuk.eim.api.domain.RtnMsg;
import com.dongkuk.eim.exception.BizException;
import com.dongkuk.eim.web.stnd.service.CmonCdMngService;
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
 * 공통코드
 */
@RestController
@RequestMapping("common./sys")
public class CommonCodeController {

	private final Logger log = LogManager.getLogger(this.getClass());

	@Autowired
	private CmonCdMngService service;

	// 공통코드 > 코드그룹 조회
	@RequestMapping("/code/getParentCodeList.eim")
	public RtnMsg<Map<String, Object>> getParentCodeList(@RequestBody Map<String, Object> params) throws BizException {
		List<Map<String, Object>> list = service.getParentCodeList(params);

		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("list", list);

		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<Map<String, Object>>();
		rtnMsg.setRtnData(rtnMap);

		return rtnMsg;
	}

	// 공통코드 > 코드 목록 조회(사용 중만)
	@RequestMapping("/code/getCodeList.eim")
	public RtnMsg<Map<String, Object>> getCodeList(@RequestBody Map<String, Object> params) throws BizException {
		List<Map<String, Object>> list = service.getCodeList(params);

		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("list", list);

		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<Map<String, Object>>();
		rtnMsg.setRtnData(rtnMap);
		return rtnMsg;
	}

	// 공통코드 > 코드 목록 조회(상세정보/미사용 포함)
	@RequestMapping("/code/getCodeListAll.eim")
	public RtnMsg<Map<String, Object>> getCodeListAll(@RequestBody Map<String, Object> params) throws BizException {
		List<Map<String, Object>> list = service.getCodeListAll(params);

		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("list", list);

		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<Map<String, Object>>();
		rtnMsg.setRtnData(rtnMap);
		return rtnMsg;
	}

	// 공통_코드_관리 중복 체크 : cmonCdGrp
	@RequestMapping("/code/chkDupSaveBase.eim")
	public RtnMsg<Map<String, Object>> chkDupSaveBase(@RequestBody List<Map<String, Object>> params) throws BizException {
		int dupCnt = 0;

		for (int i = 0; i < params.size(); i++) {
			dupCnt += service.chkDupSaveBase(params.get(i));
		}

		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("dupCnt", dupCnt);

		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<Map<String, Object>>();
		rtnMsg.setRtnData(rtnMap);
		return rtnMsg;
	}

	// 공통코드 > 코드그룹 목록 저장
	@RequestMapping("/code/saveParentCodeList.eim")
	public RtnMsg<Map<String, Object>> saveParentCodeList(@RequestBody List<Map<String, Object>> params) throws BizException {
		service.saveParentCodeList(params);
		return new RtnMsg<>();
	}


	// 공통_코드_관리 중복 체크 : cmonCdSpec
	@RequestMapping("/code/chkDupSaveDetl.eim")
	public RtnMsg<Map<String, Object>> chkDupSaveDetl(@RequestBody List<Map<String, Object>> params) throws BizException {
		int dupCnt = 0;

		for (int i = 0; i < params.size(); i++) {
			dupCnt += service.chkDupSaveDetl(params.get(i));
		}

		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("dupCnt", dupCnt);

		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<Map<String, Object>>();
		rtnMsg.setRtnData(rtnMap);

		return rtnMsg;
	}

	// 공통_코드_관리 저장 : cmonCdSpec
	@RequestMapping("/code/saveCmonCdSpecList.eim")
	public RtnMsg<Map<String, Object>> saveCmonCdSpecList(@RequestBody List<Map<String, Object>> params) throws BizException {
		service.saveCmonCdSpecList(params);
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		return rtnMsg;
	}

}
