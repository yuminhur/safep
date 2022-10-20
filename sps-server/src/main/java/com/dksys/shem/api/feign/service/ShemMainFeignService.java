package com.dksys.shem.api.feign.service;

import java.util.HashMap;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dksys.shem.api.feign.client.ShemMainFeignClient;
import com.dksys.shem.exception.BizException;
import com.dksys.shem.web.cmon.vo.FileVO;

@Service // jcw check 꼭 필요한지 !! 
//@Configuration // jcw check 꼭 필요한지 !!
public class ShemMainFeignService {
	
	private final Logger log = LogManager.getLogger(this.getClass());	
	
	@Autowired
	ShemMainFeignClient shemMainfeignClient;
	
//	public Map<String, Object> testFeign(Map<String, Object> params) throws BizException {
//		
//		System.out.println("jcw sps-server Feign service params :: " + params);
//		
////		Map<String, Object> result = this.testFeign2(params);
//		
////		return shemMainfeignClient.testFeign(params);
//		return shemMainfeignClient.testFeign();
//	}
//	
//	public Map<String, Object> testFeign2(Map<String, Object> params) throws BizException {
//		
//		System.out.println("jcw sps-server Feign2 service params :: " + params);
////		shemMainfeignClient.testFeign2(params);
//		Map<String, Object> result = shemMainfeignClient.testFeign2(params);
//		
//
////		String str = "jcw";
////		String result = shemMainfeignClient.testFeign2(str);
//		
//		log.info("jcw result :: {} ", result);
//		
//		return result;
//	}
	
	public Map<String, Object> filesUpload(FileVO files) throws BizException {
		
		log.info("filesUpload Service");
		log.debug("shemMainFeignService(files얌)"+files);
		
		Map<String, Object> rtnMap = shemMainfeignClient.filesUpload(files);
		
		log.info("reuslt :: {} ", rtnMap);
		
		return rtnMap;
	}
}
