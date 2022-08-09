package com.dksys.shem.web.rprt.service;

import java.util.List;
import java.util.Map;

import com.dksys.shem.exception.BizException;

public interface WorkCharEvlRprtService
{
	List<Map<String, Object>> searchWorkCharRprtList(Map<String, Object> params) throws BizException;
	
	int searchWorkCharRprtTotalCount(Map<String, Object> params) throws BizException;
}
