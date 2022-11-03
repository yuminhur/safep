package com.dongkuk.eim.web.esg.service;

import com.dongkuk.eim.exception.BizException;

import java.util.List;
import java.util.Map;

public interface YearService {

	List<Map<String, Object>> getYears(Map<String, Object> params) throws BizException;

	void saveYears(List<Map<String, Object>> list) throws BizException;

}