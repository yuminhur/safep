package com.dksys.shem.web.cmon.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;

import com.dksys.shem.api.domain.SessionVO;
import com.dksys.shem.exception.BizException;
import com.dksys.shem.util.GEUtil;

@Service("JobStrsEvlAnalService")
public class JobStrsEvlAnalServiceImpl implements JobStrsEvlAnalService
{		
	
	private final Logger log = LogManager.getLogger(this.getClass());
	
	@Resource(name="sqlSessionTemplate")
	private SqlSessionTemplate dao;
	

	// 직무_스트레스_평가_결과 저장용 데이터 조회
	public Map<String, Object> searchJobStrsEvlRsltTdo (String srvyNo, String srvyRd, String trgtUserId, String sexCd) {
		
		Map<String, Object> params = new HashMap<>();
		
		params.put("srvyNo", srvyNo);
		params.put("srvyRd", srvyRd);
		params.put("trgtUserId", trgtUserId);
		params.put("sexCd", sexCd);
		
		return searchRsltTdo(params);				
	}
	
	// 직무_스트레스_평가_결과 저장
	public void saveJobStrsEvlRsltTdo (String srvyNo, String srvyRd, String trgtUserId, String sexCd, String comOrgId) throws BizException {
		
		if (srvyNo.isEmpty() || srvyRd.isEmpty() || trgtUserId.isEmpty() || sexCd.isEmpty()) {
			throw new BizException("ECOM999", new String[]{"설문번호, 설문회차, 사용자id 중 필수 값이 누락되었습니다."});
		}
		
		SessionVO vo = GEUtil.getSessionVO();
				
		Map<String, Object> params = new HashMap<>();		
		params.put("srvyNo", srvyNo);
		params.put("srvyRd", srvyRd);
		params.put("trgtUserId", trgtUserId);
		params.put("sexCd", sexCd);
		params.put("userId", vo.getUserId());
		
		
		params.put("comOrgId", comOrgId);
		
		
		int saveCnt = 0;
		saveCnt = dao.insert("cmon.anal.saveJobStrsEvlRsltTdo", params);
		if ( saveCnt == 0 ) {
			throw new BizException("ECOM999", new String[]{"설문 결과 저장이 실패하였습니다."});
		}
	}
	
	private Map<String, Object> searchRsltTdo (Map<String, Object> params) {
		
		return dao.selectOne("cmon.anal.searchJobStrsEvlRsltTdo", params);
	}	
	
}
