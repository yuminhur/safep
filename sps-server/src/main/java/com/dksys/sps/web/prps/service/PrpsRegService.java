package com.dksys.sps.web.prps.service;

import java.util.Map;

import org.springframework.web.multipart.MultipartFile;

import com.dksys.sps.exception.BizException;
public interface PrpsRegService {
	
	public Map<String, Object> searchPrpsRegInfo(Map<String, Object> params) throws BizException;
	
	void deletePrpsRegInfo(Map<String, Object> params) throws BizException;
	
	void savePrpsRegInfo(MultipartFile[] cntnFiles,
						   MultipartFile[] befrFiles,
						   MultipartFile[] aftrFiles,
						   MultipartFile[] atchFiles,
						   Map<String, Object> params) throws BizException;
}
