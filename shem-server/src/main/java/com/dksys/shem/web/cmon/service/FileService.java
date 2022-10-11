package com.dongkuk.eim.web.cmon.service;

import java.util.Map;

import org.springframework.web.multipart.MultipartFile;

import com.dongkuk.eim.exception.BizException;
//import com.dongkuk.eim.web.cmon.vo.F‎ileVO;

public interface FileService
{
	public static final String SYS_DIV_SES = "SES";
	public static final String SYS_DIV_SPS = "SPS";
	
	public static final String SUB_DIV_PRPS = "PRPS";
	
//	void uploadFile(F‎ileVO vo) throws BizException;
	
	void uploadFile(MultipartFile[] files, Map<String, Object> params)  throws BizException;
	
}
