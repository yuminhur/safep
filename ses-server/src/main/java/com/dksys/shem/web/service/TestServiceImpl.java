package com.dksys.shem.web.service;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;

@Service("testService")
public class TestServiceImpl implements TestService
{
	@Resource(name="sqlSessionTemplate")
	private SqlSessionTemplate dao;
	
	@Override
	public List<Map<String, String>> search()
	{
		return dao.selectList("test.select");
	}
	
	@Override
	public List<Map<String, String>> downloadExcel()
	{
		return dao.selectList("test.downloadExcel");
	}
}
