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

	public Map<String, Object> searchPrpsRegInfo(Map<String, Object> params) throws BizException {		
		
		return dao.selectOne("prps.prpsReg.searchPrpsRegInfo", params);
		
	}
	
	public void deletePrpsRegInfo(Map<String, Object> params) throws BizException {
		
		int cnt = 0;		
		cnt = dao.update("prps.prpsReg.deletePrpsRegInfo", params);
		
		if(cnt != 1) {
			throw new BizException("ECOM999", new String[] {"제안 삭제 처리 중 오류가 발생하였습니다."});
		}
		
	}
	
	public void insertPrpsRegInfo(Map<String, Object> params) throws BizException {
		
		int cnt = 0;
		
		cnt = dao.insert("prps.prpsReg.insertPrpsRegInfo", params);
		
		if(cnt != 1) {
			throw new BizException("ECOM999", new String[] {"제안 저장 처리 중 오류가 발생하였습니다."});
		}
	}
}
