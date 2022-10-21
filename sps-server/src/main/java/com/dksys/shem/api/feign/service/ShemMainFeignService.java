package com.dksys.shem.api.feign.service;

import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.dksys.shem.api.feign.client.ShemMainFeignClient;
import com.dksys.shem.exception.BizException;

@Service
public class ShemMainFeignService {
	
	private final Logger log = LogManager.getLogger(this.getClass());	
	
	@Autowired
	ShemMainFeignClient shemMainfeignClient;	
	
	public Map<String, Object> filesUpload(MultipartFile[] files, String sysDivCd, String subDiv, String imgTypeCd) throws BizException {
		
		log.info("filesUpload Service");
		log.debug("shemMainFeignService(files얌)"+files);
		
		Map<String, Object> rtnMap = shemMainfeignClient.filesUpload(files, sysDivCd, subDiv, imgTypeCd);
		
		log.info("reuslt :: {} ", rtnMap);
		
		return rtnMap;
	}
}
