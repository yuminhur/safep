package com.dksys.shem.web.cmon.service;

import java.util.Map;

import org.springframework.web.multipart.MultipartFile;

import com.dksys.shem.exception.BizException;

public interface FileService
{	
	void uploadFile(MultipartFile[] files, Map<String, Object> params)  throws BizException;
	
}
