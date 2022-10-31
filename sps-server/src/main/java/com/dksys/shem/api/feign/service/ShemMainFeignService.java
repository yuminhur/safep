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

/*@Configuration
@EnableFeignClients(basePackages = "com.dksys.shem.api.feign.client")*/
@Service
public class ShemMainFeignService {
	
	private final Logger log = LogManager.getLogger(this.getClass());	
	
	@Autowired
	private static ShemMainFeignClient shemMainfeignClient;	
	
	public RtnMsg<List<String>> filesUpload(MultipartFile[] files, String subDiv) throws BizException {
		
		log.info("filesUpload Service");
		log.debug("shemMainFeignService(files얌)"+files);
		
		RtnMsg<List<String>> rtnMsg = new RtnMsg<>();
		
		if(files.length != 0) {
			rtnMsg = shemMainfeignClient.filesUpload(files, "SPS", subDiv);
		}
		
		log.info("reuslt :: {} ", rtnMsg.getRtnData());
		
		return rtnMsg;
	}
	
	public RtnMsg<Map<String, Object>> searchFileTest(Map<String, Object> params) throws BizException {
		
		log.info("searchFileTest Service");
		log.debug("shemMainFeignService(params얌)"+params);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		
		rtnMsg = shemMainfeignClient.searchFileTest(params);
		
		log.info("jcw searchFileTest FS reuslt :: {} ", rtnMsg.getRtnData());
		
		return rtnMsg;
	}
	
	public RtnMsg<Map<String, Object>> searchFileFeign(Map<String, Object> params) throws BizException {
		
		log.info("searchFileFeign Service");
		log.debug("shemMainFeignService(params얌)"+params);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		
		rtnMsg = shemMainfeignClient.searchFileFeign(params);
		
		log.info("jcw searchFileFeign FS reuslt :: {} ", rtnMsg.getRtnData());
		
		return rtnMsg;
	}
	
	public RtnMsg<Map<String, Object>> searchFile(List<String> filesNo) throws BizException {
		
		log.info("searchFile Service");
		log.debug("shemMainFeignService(filesNo얌)"+filesNo);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		
		if(filesNo.size() != 0) {
			log.info("jcw searchFile FS if {} ", filesNo);
			rtnMsg = shemMainfeignClient.searchFile(filesNo);
		}
		
		log.info("jcw searchFile FS reuslt :: {} ", rtnMsg.getRtnData());
		
		return rtnMsg;
	}
	
	public RtnMsg<Map<String, Object>> searchFileInfo(String filesNo) throws BizException {
		
		log.info("searchFileInfo Service");
		log.debug("shemMainFeignService(filesNo얌)"+filesNo);
		
		RtnMsg<Map<String, Object>> rtnMsg = shemMainfeignClient.searchFileInfo(filesNo);
		
		log.info("jcw searchFileInfo FS reuslt :: {} ", rtnMsg.getRtnData());
		
		return rtnMsg;
	}
	
	public RtnMsg<Map<String, Object>> deleteFiles(List<String> filesNo) throws BizException {
		
		log.info("deleteFiles Service");
		log.debug("shemMainFeignService(filesNo얌)"+filesNo);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		
		if(filesNo.size() != 0) {
			log.info("jcw deleteFiles FS if ");
			rtnMsg = shemMainfeignClient.deleteFiles(filesNo);
		}
		
		log.info("jcw deleteFiles FS reuslt :: {} ", rtnMsg.getRtnData());
		
		return rtnMsg;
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
