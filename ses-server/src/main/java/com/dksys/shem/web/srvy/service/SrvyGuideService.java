package com.dksys.shem.web.srvy.service;

import java.util.List;
import java.util.Map;

import com.dksys.shem.exception.BizException;

public interface SrvyGuideService
{
	Map<String,Object> searchSrvyInfo(Map<String, Object> params) throws BizException;
	
	List<Map<String, Object>> getNewSrvyInfoList(Map<String, Object> params) throws BizException;
	
}
