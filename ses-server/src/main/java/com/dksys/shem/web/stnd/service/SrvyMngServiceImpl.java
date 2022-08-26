package com.dksys.shem.web.stnd.service;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;

import com.dksys.shem.exception.BizException;

@Service("SrvyMngService")
public class SrvyMngServiceImpl implements SrvyMngService
{
	private final Logger log = LogManager.getLogger(this.getClass());
			
	@Resource(name="sqlSessionTemplate")
	private SqlSessionTemplate dao;
	
	// 설문_관리 조회
	public List<Map<String, Object>> searchSrvyMngList(Map<String, Object> params) throws BizException
	{
		return dao.selectList("srvy.srvyMng.searchSrvyMngList", params);
	}
	
	// 설문_관리 조회 totalCount
	public int searchSrvyMngListTotalCount(Map<String, Object> params) throws BizException
	{	
		return dao.selectOne("srvy.srvyMng.searchSrvyMngListTotalCount", params);
	}
	
	// 설문_관리 조회 : 시행연도
	public List<Map<String, Object>> searchSrvyEnfcYyList() throws BizException
	{	
		return dao.selectList("srvy.srvyMng.searchSrvyEnfcYyList");
	}
	
	
}
