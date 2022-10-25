package com.dksys.shem.api.feign.service;

import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.dksys.shem.api.domain.RtnMsg;
import com.dksys.shem.api.feign.client.ShemMainFeignClient;
import com.dksys.shem.exception.BizException;
import com.dksys.shem.web.cmon.vo.FileVO;

@Service
public class ShemMainFeignService {
	
	private final Logger log = LogManager.getLogger(this.getClass());	
	
	@Autowired
	ShemMainFeignClient shemMainfeignClient;	
	
	public RtnMsg<List<String>> filesUpload(MultipartFile[] files, String subDiv) throws BizException {
		
		log.info("filesUpload Service");
		log.debug("shemMainFeignService(files얌)"+files);
		
		RtnMsg<List<String>> rtnFilesNo = new RtnMsg<>();
		
		if(files.length != 0) {
			rtnFilesNo = shemMainfeignClient.filesUpload(files, "SPS", subDiv);
		}
		
		log.info("reuslt :: {} ", rtnFilesNo.getRtnData());
		
		return rtnFilesNo;
	}
	
//	public RtnMsg<List<String>> filesUploadTest(FileVO files) throws BizException {
//		
//		log.info("filesUpload Service TEST");
//		log.debug("shemMainFeignService(files얌)"+files);
//		
//		RtnMsg<List<String>> rtnFilesNo = new RtnMsg<>();
//		
//		shemMainfeignClient.filesUploadTest(files);
//		
//		log.info("reuslt :: {} ", rtnFilesNo.getRtnData());
//		
//		return rtnFilesNo;
//	}

}
