package com.dksys.shem.web.test.service;

import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dksys.shem.api.feign.service.ShemMainFeignService;
import com.dksys.shem.exception.BizException;
import com.dksys.shem.web.cmon.vo.FileVO;

@Service("feignTestService")
public class FeignTestServiceImpl implements FeignTestService {
	
	private final Logger log = LogManager.getLogger(this.getClass());
	
	@Autowired
	private ShemMainFeignService shemMainFeignService;
	
//	public Map<String, Object> testFeign(Map<String, Object> params) throws BizException {
//		
//		System.out.println("jcw sps-server serviceImpl params :: " + params);
//		return shemMainFeignService.testFeign(params);
//	}
//	
//	public Map<String, Object> testFeign2(Map<String, Object> params) throws BizException {
//		
//		log.info("jcw serviceImpl testFeign2 params :: {} ", params);
//		return shemMainFeignService.testFeign2(params);
//	}
	
	public Map<String, Object> filesUpload(Map<String, Object> params) throws BizException {
		
		log.info("jcw filesUpalod params :: {} ", params);
		
		String feignName = "${feign.name}";
		log.info("jcw config :: {} ", feignName);
		
		FileVO files = new FileVO();
		
		files.setField1("filed1");
		files.setField2("filed2");
		
		return shemMainFeignService.filesUpload(files);
	}
}
