package com.dksys.shem.web.stat.service;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;

import com.dksys.shem.exception.BizException;

@Service("prpsStatService")
public class PrpsStatServiceImpl implements PrpsStatService {

	@Resource(name="sqlSessionTemplate")
	private SqlSessionTemplate dao;
	
	//제안현황 조회
	public List<Map<String, Object>> searchPrpsStat(Map<String, Object> params)  throws BizException{
				
		 List<Map<String, Object>> resultList =  dao.selectList("stat.prpsStat.searchPrpsStat", params);
		 
		 return resultList;
	}
	
	//제안현황cnt 조회
	public int searchPrpsStatTotalCount(Map<String, Object> params) throws BizException{
		
		return dao.selectOne("stat.prpsStat.searchPrpsStatTotalCount", params);
	}
}
