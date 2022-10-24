package com.dongkuk.eim.web.common.service;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;

@Service("cmonService")
public class CmonServiceImpl implements CmonService 
{
	@Resource(name="sqlSessionTemplate")
	private SqlSessionTemplate dao;
	
	public List<Map<String, String>> searchOrgTree(Map<String, String> params)
	{
		return dao.selectList("common.searchOrgTree", params);
	}
	
	public List<Map<String, String>> searchOrgPersonTree(Map<String, String> params)
	{
		return dao.selectList("common.searchOrgPersonTree", params);
	}
	
	public List<Map<String, String>> searchCmonCdList(Map<String, String> params)
	{
		return dao.selectList("code.searchCmonCdList", params);
	}
}
