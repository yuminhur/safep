package com.dksys.shem.web.cmon.controller;

import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.dksys.shem.api.domain.RtnMsg;
import com.dksys.shem.exception.BizException;
import com.dksys.shem.web.cmon.service.FileService;
import com.dksys.shem.web.cmon.service.SampleService;
@RequestMapping("/sys")
@RestController
public class SampleController
{
	private final Logger log = LogManager.getLogger(this.getClass());
	
	@Autowired
	private SampleService sampleService;
	
	@Autowired
	private FileService fileService;
	
	
	@RequestMapping("/cmon/sample/saveData.sm")
	public RtnMsg<Map<String, Object>> saveData(@RequestPart(value="files",required=false) MultipartFile[] files,
			                                    @RequestPart(value="params",required=false) Map<String, Object> params)throws BizException
	{
		fileService.uploadFile(files, params);				
		return new RtnMsg<>();
	}
	
}
