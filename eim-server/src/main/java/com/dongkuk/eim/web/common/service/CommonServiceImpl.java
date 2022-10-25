package com.dongkuk.eim.web.common.service;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

@Service
public class CommonServiceImpl implements CommonService {

	@Resource(name = "sqlSessionTemplate")
	private SqlSessionTemplate dao;

	@Resource(name = "userSqlSessionTemplate")
	private SqlSessionTemplate userDao;

	public List<Map<String, String>> getOrgTree(Map<String, String> params) {
		return userDao.selectList("common.org.getOrgTree", params);
	}

	public List<Map<String, String>> searchOrgPersonTree(Map<String, String> params) {
		return userDao.selectList("common.org.searchOrgPersonTree", params);
	}

	public List<Map<String, String>> searchCmonCdList(Map<String, String> params) {
		return dao.selectList("code.searchCmonCdList", params);
	}

}
