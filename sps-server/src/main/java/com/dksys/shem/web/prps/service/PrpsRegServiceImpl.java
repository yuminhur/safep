package com.dksys.shem.web.prps.service;

import java.util.Map;
import javax.annotation.Resource;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;
import com.dksys.shem.exception.BizException;

@Service("prpsRegService")
public class PrpsRegServiceImpl implements PrpsRegService {
	
	@Resource(name = "sqlSessionTemplate")
	private SqlSessionTemplate dao;

	public Map<String, Object> searchPrpsInfo(Map<String, Object> params) throws BizException {		
		
		return dao.selectOne("prps.prpsReg.searchPrpsInfo", params);		
	}
}
