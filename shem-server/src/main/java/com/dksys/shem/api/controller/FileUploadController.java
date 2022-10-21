package com.dksys.shem.api.controller;

import java.util.HashMap;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.dksys.shem.api.domain.RtnMsg;
import com.dksys.shem.exception.BizException;
import com.dksys.shem.web.cmon.service.FileService;

@RestController
public class FileUploadController {
	private final Logger log = LogManager.getLogger(this.getClass());

	@Autowired
	private FileService fileService;

	@RequestMapping("/V1/filesUpload.sm")
	public RtnMsg<Map<String, Object>> filesUpload(@RequestPart MultipartFile[] files, @RequestParam String sysDivCd, @RequestParam String subDiv) {
		
		log.info("shem-server filesUpload files ::  " + files);
		log.info("shem-server filesUpload sysDivCd ::  " + sysDivCd);
		log.info("shem-server filesUpload subDiv ::  " + subDiv);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		
		Map<String, Object> rtnMap = new HashMap<>();
	
			try {
				
				rtnMap = fileService.uploadFile(files, sysDivCd, subDiv);
				
			} catch ( BizException e ) {
				rtnMsg.setRtnCd("ECOM999");
				rtnMsg.setRtnMsg("오류임");
			}
			
			rtnMsg.setRtnData(rtnMap);
	
		return rtnMsg;
	}

}