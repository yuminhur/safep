package com.dksys.shem.web.test.service;

import java.util.Map;

import com.dksys.shem.exception.BizException;

public interface FeignTestService {
	
//	public Map<String, Object> testFeign(Map<String, Object> params) throws BizException;	
//	public Map<String, Object> testFeign2(Map<String, Object> params) throws BizException;
	
	public Map<String, Object> filesUpload(Map<String, Object> params) throws BizException;

}
