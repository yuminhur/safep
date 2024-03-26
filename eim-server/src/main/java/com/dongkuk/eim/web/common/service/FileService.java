package com.dongkuk.eim.web.common.service;

import com.dongkuk.eim.exception.BizException;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

public interface FileService {

	List<Map<String, Object>> getFiles(Map<String, Object> params) throws BizException;

	List<Map<String, Object>> uploadFiles(MultipartFile[] files, Map<String, Object> param) throws BizException;

	List<Map<String, Object>>  uploadFormFile(MultipartFile[] files, Map<String, Object> param) throws BizException, InvalidFormatException;
	
	Map<String, Object> deleteFormFileInfo(Map<String, Object> params) throws BizException;
	 
	
	
//	void deleteFile(String fileNo) throws BizException;
//
//	void deleteFile(List<String> filesNo) throws BizException;
//
//	Map<String, Object> searchFile(String fileNo) throws BizException;
//
//	List<Map<String, Object>> searchFile(List<String> filesNo) throws BizException;
}