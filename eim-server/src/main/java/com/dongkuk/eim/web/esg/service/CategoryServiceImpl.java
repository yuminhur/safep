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
public class CategoryServiceImpl implements CategoryService {

	private final Logger log = LogManager.getLogger(this.getClass());

	@Resource(name = "sqlSessionTemplate")
	private SqlSessionTemplate dao;

	@Override
	public List<Map<String, Object>> getCategories(Map<String, Object> params) throws BizException {
		return dao.selectList("esg.category.getCategories", params);
	}

	@Override
	public void saveCategories(List<Map<String, Object>> params) throws BizException {
		for (Map<String, Object> map : params) {
			switch (String.valueOf(map.get("crud"))) {
				case "C":
					dao.selectList("esg.category.insertCategory", map);
					break;
				case "U":
					dao.selectList("esg.category.updateCategory", map);
					break;
			}
		}
	}

}
