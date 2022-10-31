package com.dksys.shem.web.prps.controller;

import java.util.HashMap;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.dksys.shem.api.domain.RtnMsg;
import com.dksys.shem.api.feign.client.ShemMainFeignClient;
import com.dksys.shem.exception.BizException;
import com.dksys.shem.web.prps.service.PrpsRegService;

/*@Configuration
@EnableFeignClients(basePackages = "com.dksys.shem.api.feign.client")*/
@RestController
public class PrpsRegController {
	private final Logger log = LogManager.getLogger(this.getClass());
	
	@Autowired
	private PrpsRegService prpsRegService; 
	
//	@Autowired
//	private ShemMainFeignClient shemMainfeignClient;
	
	@RequestMapping("/sps/prps/prpsReg/searchPrpsRegInfo.sp")
	public RtnMsg<Map<String, Object>> searchPrpsRegInfo(@RequestBody Map<String, Object> params) throws BizException {
		
		Map<String, Object> rtnMap = new HashMap<>();		
		rtnMap.put("prpsRegInfo", prpsRegService.searchPrpsRegInfo(params));
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();		
		rtnMsg.setRtnData(rtnMap);
		
		return rtnMsg;
		
	}
	
	@RequestMapping("/sps/prps/prpsReg/searchFileFeign.sp")
	public RtnMsg<Map<String, Object>> searchFileFeign(@RequestBody Map<String, Object> params) throws BizException {
		
		Map<String, Object> rtnMap = new HashMap<>();		
		
//		log.info("jcw searchFileFeign controller :: 1");
//		shemMainfeignClient.searchFileFeign(params);
//		log.info("jcw searchFileFeign controller :: 1");
		
		rtnMap.put("prpsRegInfo", prpsRegService.searchFileFeign(params));
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();		
		rtnMsg.setRtnData(rtnMap);
		
		return rtnMsg;
		
	}
	
	@RequestMapping("/sps/prps/prpsReg/deletePrpsRegInfo.sp")
	public RtnMsg<Map<String, Object>> deletePrpsRegInfo(@RequestBody Map<String, Object> params) throws BizException {
		
		
		prpsRegService.deletePrpsRegInfo(params);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		
		return rtnMsg;
		
	}

	@RequestMapping("/sps/prps/prpsReg/savePrpsRegInfo.sp")
	public RtnMsg<Map<String, Object>> savePrpsRegInfo(@RequestPart(value="cntnFiles",required=false) MultipartFile[] cntnFiles
													, @RequestPart(value="befrFiles",required=false) MultipartFile[] befrFiles
													, @RequestPart(value="aftrFiles",required=false) MultipartFile[] aftrFiles
													, @RequestPart(value="atchFiles",required=false) MultipartFile[] atchFiles
	    											, @RequestPart(value="params",required=false) Map<String, Object> params)throws BizException {
		

		log.debug("prpsRegController(cntnFiles얌):"+cntnFiles.length);
		log.debug("prpsRegController(befrFiles얌):"+befrFiles.length);
		log.debug("prpsRegController(aftrFiles얌):"+aftrFiles.length);
		log.debug("prpsRegController(atchFiles얌):"+atchFiles.length);
		log.debug("prpsRegController(params얌):"+params);

		prpsRegService.savePrpsRegInfo(cntnFiles, befrFiles, aftrFiles, atchFiles, params);
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		
		return rtnMsg;
	}

}
