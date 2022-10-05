package com.dksys.shem.web.cmon.service;

import java.util.List;
import java.util.Map;

import com.dksys.shem.exception.BizException;

public interface SampleService
{
	public void saveData(Map<String, Object> params)throws BizException;	
}
