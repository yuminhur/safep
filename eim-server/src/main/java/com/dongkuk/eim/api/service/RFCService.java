package com.dongkuk.eim.api.service;

import java.util.List;
import java.util.Map;

import com.dongkuk.eim.api.domain.HrVO;
 
public interface RFCService
{
	HrVO getHrInfo(String empNo);


	List<Map<String, Object>> getSapinfoData(Map<String, Object> param);
}
