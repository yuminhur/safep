package com.dksys.shem.api.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.dksys.shem.api.domain.RtnMsg;
import com.dksys.shem.exception.BizException;
import com.dksys.shem.web.cmon.service.FileService;
import com.dksys.shem.web.cmon.vo.FileVO;

@RestController
public class FileUploadController {
	private final Logger log = LogManager.getLogger(this.getClass());

	@Autowired
	private FileService fileService;

	@RequestMapping("/V1/filesUpload.sm")
	public RtnMsg<List<String>> filesUpload(@RequestPart MultipartFile[] files, @RequestParam String sysDivCd, @RequestParam String subDiv) {
		
		log.info("shem-server filesUpload files ::  " + files);
		log.info("shem-server filesUpload sysDivCd ::  " + sysDivCd);
		log.info("shem-server filesUpload subDiv ::  " + subDiv);
		
		RtnMsg<List<String>> rtnMsg = new RtnMsg<>();
		
		List<String> result = new ArrayList<>();
	
			try {
				
				result = fileService.uploadFile(files, sysDivCd, subDiv);
				
			} catch ( BizException e ) {
				rtnMsg.setRtnCd("ECOM999");
				rtnMsg.setRtnMsg("오류임");
			}
			
			log.info("jcw shem-server result :: {} ", result);
			
			rtnMsg.setRtnData(result);
	
		return rtnMsg;
	}
	
	@RequestMapping("/V1/searchFile.sm")
	public RtnMsg<Map<String, Object>> searchFile(@RequestParam List<String> filesNo) {
		
		log.info("shem-server searchFile filesNo ::  " + filesNo);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();		
		List<Map<String, Object>> result = new ArrayList<>();
			
			try {
				
				result = fileService.searchFile(filesNo);
				
			} catch ( BizException e ) {
				rtnMsg.setRtnCd("ECOM999");
				rtnMsg.setRtnMsg("오류임");
			}

			Map<String, Object> rtnMap = new HashMap<>();
			rtnMap.put("filesList", result);
			
			log.info("jcw shem-server result :: {} ", result);
			
			rtnMsg.setRtnData(rtnMap);
	
		return rtnMsg;
	}
	
	@GetMapping("/V1/searchFileInfo.sm")
	public RtnMsg<Map<String, Object>> searchFileInfo(@RequestParam String filesNo) {
		
		log.info("shem-server searchFile filesNo ::  " + filesNo);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();		
		Map<String, Object> result = new HashMap<>();
			
			try {
				
				result = fileService.searchFile(filesNo);
				
			} catch ( BizException e ) {
				rtnMsg.setRtnCd("ECOM999");
				rtnMsg.setRtnMsg("오류임");
			}

			Map<String, Object> rtnMap = new HashMap<>();
			rtnMap.put("filesInfo", result);
			
			log.info("jcw shem-server result :: {} ", result);
			
			rtnMsg.setRtnData(rtnMap);
	
		return rtnMsg;
	}
	
	@RequestMapping("/V1/searchFileTest.sm")
	public RtnMsg<Map<String, Object>> searchFileTest(@RequestBody Map<String, Object> params) {
		
		log.info("shem-server searchFileTest params ::  " + params);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();		
		List<Map<String, Object>> result = new ArrayList<>();
//			
//			try {
//				
//				result = fileService.searchFile(filesNo);
//				
//			} catch ( BizException e ) {
//				rtnMsg.setRtnCd("ECOM999");
//				rtnMsg.setRtnMsg("오류임");
//			}

			Map<String, Object> rtnMap = new HashMap<>();
			rtnMap.put("filesList", result);
			
			log.info("jcw shem-server result :: {} ", result);
			
			rtnMsg.setRtnData(rtnMap);
	
		return rtnMsg;
	}
	
	@RequestMapping("/V1/deleteFiles.sm")
	public RtnMsg<Map<String, Object>> deleteFiles(@RequestParam List<String> filesNo) {
		
		log.info("shem-server deleteFile filesNo ::  " + filesNo);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();		
		List<Map<String, Object>> result = new ArrayList<>();
			
			try {
				
				fileService.deleteFile(filesNo);
				
			} catch ( BizException e ) {
				rtnMsg.setRtnCd("ECOM999");
				rtnMsg.setRtnMsg("오류임");
			}

			Map<String, Object> rtnMap = new HashMap<>();
			rtnMap.put("filesList", result);
			
			log.info("jcw shem-server result :: {} ", result);
			
			rtnMsg.setRtnData(rtnMap);
	
		return rtnMsg;
	}
	
//	@RequestMapping("/V1/filesUpload.sm")
//	public RtnMsg<List<String>> filesUploadTest(@ModelAttribute FileVO files) {
//		
//		log.info("shem-server filesUpload TEST files ::  " + files);
//		
//		RtnMsg<List<String>> rtnMsg = new RtnMsg<>();
//		
//		List<String> result = new ArrayList<>();
//	
////			try {
////				
////				result = fileService.uploadFile(files, sysDivCd, subDiv);
////				
////			} catch ( BizException e ) {
////				rtnMsg.setRtnCd("ECOM999");
////				rtnMsg.setRtnMsg("오류임");
////			}
//			
//			log.info("jcw shem-server result :: {} ", result);
//			
//			rtnMsg.setRtnData(result);
//	
//		return rtnMsg;
//	}

}