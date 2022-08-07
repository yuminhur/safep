package com.dksys.shem.web.srvy.service;

import java.util.List;
import java.util.Map;

import com.dksys.shem.exception.BizException;

public interface SrvyPrcsService
{
	List<Map<String,Object>> searchQustList(Map<String, Object> params) throws BizException;
	
	public void saveEvlRslt(Map<String, Object> params) throws BizException;
}
