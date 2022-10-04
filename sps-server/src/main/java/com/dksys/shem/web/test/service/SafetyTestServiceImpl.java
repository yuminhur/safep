package com.dksys.shem.web.test.service;

import java.util.List;
import java.util.Map;
import javax.annotation.Resource;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;

@Service("safetyTestService")
public class SafetyTestServiceImpl implements SafetyTestService{
	
	@Resource(name="sqlSessionTemplate")
	private SqlSessionTemplate dao;
	
	public List<Map<String, Object>> safetyTest(Map<String, Object> params) {
		
		System.out.println("jcw 서비스impl !! :: ");
		return dao.selectList("safetyTest.safetyTest1", params);
	}

}
