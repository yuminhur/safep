package com.dksys.shem.web.stat.service;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;

@Service("prpsStatService")
public class PrpsStatServiceImpl implements PrpsStatService {

	@Resource(name = "sqlSessionTemplate")
	private SqlSessionTemplate dao;
	
	//제안현황 조회
	public List<Map<String, Object>> searchPspsStat(Map<String, Object> params){
		
		List<Map<String, Object>> resultList = dao.selectList("stat.prpsStat.searchPrpsStat", params);
		
		return resultList;
	}
	
	//제안현황cnt 조회
	public int searchPspsStatTotalCount(Map<String, Object> params) {
		
		return dao.selectOne("stat.prpsStat.searchPrpsStatTotalCount", params);
	}
}
