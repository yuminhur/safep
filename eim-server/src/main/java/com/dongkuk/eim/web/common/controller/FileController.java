package com.dongkuk.eim.web.common.controller;

import com.dongkuk.eim.api.domain.RtnMsg;
import com.dongkuk.eim.exception.BizException;
import com.dongkuk.eim.web.common.service.FileService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/common")
public class FileController {

	private final Logger log = LogManager.getLogger(this.getClass());

	@Autowired
	private FileService service;

	@RequestMapping("/getFiles.eim")
	public RtnMsg<Map<String, Object>> getFiles(@RequestBody Map<String, Object> param) throws BizException {
		List<Map<String, Object>> list = service.getFiles(param);
		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("list", list);
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		rtnMsg.setRtnData(rtnMap);
		return rtnMsg;
	}

	@RequestMapping("/uploadFiles.eim")
	public RtnMsg<Map<String, Object>> uploadFiles(@RequestPart MultipartFile[] files, @RequestParam Map<String, Object> param) {
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		List<Map<String, Object>> list = null;

		try {
			list = service.uploadFiles(files, param);
		} catch (BizException e) {
			rtnMsg.setRtnCd("ECOM999");
			rtnMsg.setRtnMsg("파일 업로드 중 오류가 발생하였습니다.");
		}

		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("list", list);

		rtnMsg.setRtnData(rtnMap);
		return rtnMsg;
	}
	/*
	@RequestMapping("/V1/searchFile.sm")
	public RtnMsg<Map<String, Object>> searchFile(@RequestParam List<String> filesNo) {
		log.info("shem-server searchFile filesNo ::  " + filesNo);

		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		List<Map<String, Object>> result = new ArrayList<>();

		try {
			result = service.searchFile(filesNo);
		} catch (BizException e) {
			rtnMsg.setRtnCd("ECOM999");
			rtnMsg.setRtnMsg("오류임");
		}

		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("filesList", result);

		log.info("jcw shem-server result :: {} ", result);

		rtnMsg.setRtnData(rtnMap);

		return rtnMsg;
	}

	@RequestMapping("/V1/searchFileTest.sm")
	public RtnMsg<Map<String, Object>> searchFileTest(@RequestParam String filesNo) {

		log.info("shem-server searchFileTest filesNo ::  " + filesNo);

		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		List<Map<String, Object>> result = new ArrayList<>();
//			
//			try {
//				
//				result = service.searchFile(filesNo);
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

			service.deleteFile(filesNo);

		} catch (BizException e) {
			rtnMsg.setRtnCd("ECOM999");
			rtnMsg.setRtnMsg("오류임");
		}

		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("filesList", result);

		log.info("jcw shem-server result :: {} ", result);

		rtnMsg.setRtnData(rtnMap);

		return rtnMsg;
	}
	*/

}