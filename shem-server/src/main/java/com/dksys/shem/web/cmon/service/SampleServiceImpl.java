package com.dksys.shem.web.cmon.service;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;

import com.dksys.shem.exception.BizException;

@Service("SampleService")
public class SampleServiceImpl implements SampleService
{
	private final Logger log = LogManager.getLogger(this.getClass());
			
	@Resource(name="sqlSessionTemplate")
	private SqlSessionTemplate dao;
	
	public void saveData(Map<String, Object> params) throws BizException
	{
	
	}
	
}
