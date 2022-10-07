package com.dksys.shem.web.stat.service;

import java.util.List;
import java.util.Map;

import com.dksys.shem.exception.BizException;

public interface PrpsStatService {

		//제안현황 조회
		List<Map<String, Object>> searchPspsStat(Map<String, Object> params) throws BizException;
		
		//제안현황cnt 조회
		int searchPspsStatTotalCount(Map<String, Object> params) throws BizException;
}
