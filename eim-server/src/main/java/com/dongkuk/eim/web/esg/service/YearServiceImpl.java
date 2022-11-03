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
public class YearServiceImpl implements YearService {

	private final Logger log = LogManager.getLogger(this.getClass());

	@Resource(name = "sqlSessionTemplate")
	private SqlSessionTemplate dao;

	@Override
	public List<Map<String, Object>> getYears(Map<String, Object> params) throws BizException {
		return dao.selectList("esg.year.getYears", params);
	}

	@Override
	public void saveYears(List<Map<String, Object>> list) throws BizException {
		for (Map<String, Object> map : list) {
			dao.update("esg.year.saveYear", map);
		}
	}

}
