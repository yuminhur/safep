package com.dksys.shem.web.rprt.service;

import java.util.List;
import java.util.Map;

import com.dksys.shem.exception.BizException;

public interface JobStrsEvlRprtService
{
	List<Map<String, Object>> searchJobStrsRprtList(Map<String, Object> params) throws BizException;
	int searchJobStrsRprtTotalCount(Map<String, Object> params) throws BizException;
}
