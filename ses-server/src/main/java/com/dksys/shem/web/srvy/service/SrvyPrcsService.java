package com.dksys.shem.web.srvy.service;

import java.util.Map;

import com.dksys.shem.exception.BizException;

public interface SrvyPrcsService
{
	Map<String,Object> searchSrvyInfo(Map<String, Object> params) throws BizException;
	
}
