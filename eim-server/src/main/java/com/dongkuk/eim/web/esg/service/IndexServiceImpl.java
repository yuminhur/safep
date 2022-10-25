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
public class IndexServiceImpl implements IndexService {

	private final Logger log = LogManager.getLogger(this.getClass());

	@Resource(name = "sqlSessionTemplate")
	private SqlSessionTemplate dao;

	@Override
	public List<Map<String, Object>> getIndices(Map<String, Object> params) throws BizException {
		return dao.selectList("esg.index.getIndices", params);
	}

	@Override
	public void saveIndices(List<Map<String, Object>> params) throws BizException {
		for (Map<String, Object> map : params) {
			switch (String.valueOf(map.get("crud"))) {
				case "I":
					dao.selectList("esg.index.insertIndex", map);
					break;
				case "U":
					dao.selectList("esg.index.updateIndex", map);
					break;
			}
		}
	}

	@Override
	public List<Map<String, Object>> getIndexYears(Map<String, Object> params) throws BizException {
		return dao.selectList("esg.index.getIndexYears", params);
	}

}
