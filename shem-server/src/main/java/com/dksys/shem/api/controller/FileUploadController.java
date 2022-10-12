package com.dksys.shem.api.controller;

import java.util.HashMap;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.dksys.shem.exception.BizException;
import com.dksys.shem.web.cmon.vo.FileVO;


@RestController
public class FileUploadController
{
	private final Logger log = LogManager.getLogger(this.getClass());	

//	@RequestMapping("/testFeign.sm")
//	public Map<String, Object> fileUpload() throws BizException {
//			
//		log.debug("jcw :: testFeign params ");
//		
//		Map<String, Object> rtnMap = new HashMap<>();		
//		rtnMap.put("testFeign", "testFeign 성공!");
//		
//		return rtnMap;
//
//	}
//	
//	@RequestMapping("/testFeign2.sm")
//	public Map<String, Object> fileUpload2(@RequestBody Map<String, Object> params) throws BizException {
//			
//		log.debug("jcw :: testFeign2 {} ", params);
//		
//		Map<String, Object> rtnMap = new HashMap<>();		
//		rtnMap.put("testFeign2", "testFeign2 성공!");
//		
//		return rtnMap;
//
//	}
	
	@RequestMapping("/V1/filesUpload.sm")
	public Map<String, Object> filesUpload(@RequestBody FileVO files) throws BizException {
		
		log.info("shem-server filesUpload");
		
		FileVO fileVO = files;
		
		Map<String, Object> rtnMap = new HashMap<>();
		
		rtnMap.put("reuslt", "filesUpload Succes");
		
		return rtnMap;
	}
	
}