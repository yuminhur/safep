package com.dksys.shem.api.controller;

import java.util.HashMap;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dksys.shem.api.domain.RtnMsg;
import com.dksys.shem.exception.BizException;
import com.dksys.shem.web.cmon.service.FileService;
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
	
	@Autowired
	private FileService fileService;
	
	@RequestMapping("/V1/filesUpload.sm")
	public RtnMsg filesUpload(@RequestBody FileVO files) {
		
		log.info("shem-server filesUpload : {}", files);		
		RtnMsg rtnMsg = new RtnMsg();
		
		FileVO fileVO = files;
		
		Map<String, Object> rtnMap = new HashMap<>();
		
		try {
			
			fileService.uploadFile(files);
			
			fileService.uploadFile(files.getFiles()[0], files.getParams());
			
		} catch ( BizException e ) {
			rtnMsg.setRtnCd("ECOM999");
			rtnMsg.setRtnMsg("오류임");
		}
		
		return rtnMsg;
	}
	
}