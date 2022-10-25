package com.dongkuk.eim.web.esg.service;

import com.dongkuk.eim.exception.BizException;

import java.util.List;
import java.util.Map;

public interface IndexService {

	public List<Map<String, Object>> getIndices(Map<String, Object> params) throws BizException;

	public void saveIndices(List<Map<String, Object>> params) throws BizException;

	public List<Map<String, Object>> getIndexYears(Map<String, Object> params) throws BizException;

	public void saveIndexData(List<Map<String, Object>> list, List<String> years) throws BizException;

}