package com.dongkuk.eim.web.esg.service;

import com.dongkuk.eim.exception.BizException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

@Service
public class KeyIssueServiceImpl implements KeyIssueService {

	private final Logger log = LogManager.getLogger(this.getClass());

	@Resource(name = "sqlSessionTemplate")
	private SqlSessionTemplate dao;

	@Override
	public List<Map<String, Object>> getKeyIssues(Map<String, Object> params) throws BizException {
		return dao.selectList("esg.keyIssue.getKeyIssues", params);
	}

	@Override
	public void saveKeyIssues(List<Map<String, Object>> params) throws BizException {
		for (Map<String, Object> map : params) {
			switch (String.valueOf(map.get("crud"))) {
				case "C":
					dao.selectList("esg.keyIssue.insertKeyIssue", map);
					break;
				case "U":
					dao.selectList("esg.keyIssue.updateKeyIssue", map);
					break;
			}
		}
	}

	
	@Override
	public List<Map<String, Object>> checkCategories(Map<String, Object> params) throws BizException {
		return dao.selectList("esg.keyIssue.checkCategories", params);
	}

	@Override
	public List<Map<String, Object>> checkKeyIssues(Map<String, Object> params) throws BizException {
		return dao.selectList("esg.keyIssue.checkKeyIssues", params);
	}
}
