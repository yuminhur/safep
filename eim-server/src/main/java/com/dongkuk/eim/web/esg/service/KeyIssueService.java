package com.dongkuk.eim.web.esg.service;

import com.dongkuk.eim.exception.BizException;

import java.util.List;
import java.util.Map;

public interface KeyIssueService {

	public List<Map<String, Object>> getKeyIssues(Map<String, Object> params) throws BizException;

	public void saveKeyIssues(List<Map<String, Object>> params) throws BizException;

	public List<Map<String, Object>> checkCategories(Map<String, Object> params) throws BizException;

	public List<Map<String, Object>> checkKeyIssues(Map<String, Object> params) throws BizException;    

}