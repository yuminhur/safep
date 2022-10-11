package com.dksys.shem.web.cmon.service;

import java.util.Map;

import org.springframework.web.multipart.MultipartFile;

import com.dksys.shem.exception.BizException;
//import com.dksys.shem.web.cmon.vo.F‎ileVO;

public interface FileService
{
	public static final String SYS_DIV_SES = "SES";
	public static final String SYS_DIV_SPS = "SPS";
	
	public static final String SUB_DIV_PRPS = "PRPS";
	
//	void uploadFile(F‎ileVO vo) throws BizException;
	
	void uploadFile(MultipartFile[] files, Map<String, Object> params)  throws BizException;
	
}
