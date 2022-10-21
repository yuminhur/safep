package com.dongkuk.eim.web.esg.service;

import com.dongkuk.eim.exception.BizException;

import java.util.List;
import java.util.Map;

public interface CategoryService {

	public List<Map<String, Object>> getCategories(Map<String, Object> params) throws BizException;

	public void saveCategories(List<Map<String, Object>> params) throws BizException;

}