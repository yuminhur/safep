package com.dongkuk.eim.web.common.service;

import java.util.Map;

import com.dongkuk.eim.exception.BizException;
import org.springframework.web.multipart.MultipartFile;
//import com.dongkuk.eim.web.common.vo.F‎ileVO;

public interface FileService
{
	public static final String SYS_DIV_SES = "SES";
	public static final String SYS_DIV_SPS = "SPS";
	
	public static final String SUB_DIV_PRPS = "PRPS";
	
//	void uploadFile(F‎ileVO vo) throws BizException;
	
	void uploadFile(MultipartFile[] files, Map<String, Object> params)  throws BizException;
	
}
