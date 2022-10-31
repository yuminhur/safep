package com.dksys.shem.web.prps.service;

import java.util.List;
import java.util.Map;

import org.springframework.web.multipart.MultipartFile;

import com.dksys.shem.exception.BizException;
public interface PrpsRegService {
	
	public Map<String, Object> searchPrpsRegInfo(Map<String, Object> params) throws BizException;
	
	public Map<String, Object> searchFileFeign(Map<String, Object> params) throws BizException;
	
	void deletePrpsRegInfo(Map<String, Object> params) throws BizException;
	
	void savePrpsRegInfo(MultipartFile[] cntnFiles,
						   MultipartFile[] befrFiles,
						   MultipartFile[] aftrFiles,
						   MultipartFile[] atchFiles,
						   Map<String, Object> params) throws BizException;
}
