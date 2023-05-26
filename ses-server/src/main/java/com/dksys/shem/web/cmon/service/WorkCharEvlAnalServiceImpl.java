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

@Service("workCharEvlAnalService")
public class WorkCharEvlAnalServiceImpl implements WorkCharEvlAnalService
{		
	
	private final Logger log = LogManager.getLogger(this.getClass());
	
	@Resource(name="sqlSessionTemplate")
	private SqlSessionTemplate dao; 
	

	// 근로자_특성_평가_결과 조회
	public Map<String, Object> getWorkCharEvlRsltTdo (String srvyNo, String srvyRd, String trgtUserId, String sexCd) {
		
		Map<String, Object> params = new HashMap<>();
		
		params.put("srvyNo", srvyNo);
		params.put("srvyRd", srvyRd);
		params.put("trgtUserId", trgtUserId);
		params.put("sexCd", sexCd);
		
		return searchRsltTdo(params);				
	}
	
	// 근로자_특성_평가_결과 저장
	public void saveWorkCharEvlRsltTdo (String srvyNo, String srvyRd, String trgtUserId, String sexCd, String comOrgId) throws BizException {
		
		if (srvyNo.isEmpty() || srvyRd.isEmpty() || trgtUserId.isEmpty()) {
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
		saveCnt = dao.insert("cmon.anal.saveWorkCharEvlRsltTdo", params);
		if ( saveCnt == 0 ) {
			throw new BizException("ECOM999", new String[]{"설문 결과 저장이 실패하였습니다."});
		}
	}
	
	// jcw test
	private List<Map<String, Object>> searchRsltList (Map<String, Object> params) {
		
		return dao.selectList("cmon.anal.searchWorkCharEvlRsltTdo", params);
	}
	
	private Map<String, Object> searchRsltTdo (Map<String, Object> params) {
		
		return dao.selectOne("cmon.anal.searchWorkCharEvlRsltTdo", params);
	}
	
	// jcw test
	@Override
	public Map<String, Object> getSmlAvgIdx(String srvyNo, String srvyRd, String trgtUserId)
	{	
		
		log.info("jcw a 분석 모듈 시작 :: {} / {} / {} :: ", srvyNo, srvyRd, trgtUserId);
		
		Map<String, Object> smlAvgIdx = new HashMap<>();
		
		Map<String, Object> params = new HashMap<>();
		
		params.put("srvyNo", srvyNo);
		params.put("srvyRd", srvyRd);
		params.put("trgtUserId", trgtUserId);

		log.info("jcw 분석 모듈 params :: {}", params);
		
		List<Map<String, Object>> result = this.searchRsltList(params);
		
		log.info("jcw 분석 모듈 result :: {}", result);
		
		Map<String, Object> rtnMap = new HashMap<String, Object>();
		
		for (int i = 0; i < result.size(); i++) {
			
			String qustTypeCdSml = result.get(i).get("qustTypeCdSml").toString();
			
			if (rtnMap.containsKey(qustTypeCdSml)) {
				rtnMap.put(qustTypeCdSml, Integer.parseInt(rtnMap.get(qustTypeCdSml).toString())
						+ Integer.parseInt(result.get(i).get("indc").toString()));
			} else {
				rtnMap.put(qustTypeCdSml, result.get(i).get("indc"));
			}
			
		}
		
//		result.get(0).
		
		log.info("jcw 분석 모듈 rtnMap :: {} ", rtnMap);
		
//		{
//			
//			Map<String, Object> resultMap = new HashMap<String, Object>();
//			
//			for(int i=0; i<params.size(); i++) {
//				
//				String qustTypeCdSml = params.get(i).get("qustTypeCdSml").toString();
//				String trgtUserId = params.get(i).get("trgtUserId").toString();
//				
//				if(resultMap.containsKey(qustTypeCdSml)){
//	
//					resultMap.put(qustTypeCdSml, Integer.parseInt(resultMap.get(qustTypeCdSml).toString()) 
//					+ Integer.parseInt(params.get(i).get("indc").toString()));
//					
//				} else {
//					resultMap.put(qustTypeCdSml, params.get(i).get("indc"));
//					
//				}
//			}
//			
//			log.info("jcw resultMap  :: {} ", resultMap);
//		}
		
//		// 여러 사람 중분류 값 (List)
//		{
//			Map<String, Object> resultMap2 = new HashMap<String, Object>();
//			
//			for(int i=0; i<params.size(); i++){
//				
//				String qustTypeCdMid = params.get(i).get("qustTypeCdMid").toString();
//				String trgtUserId = params.get(i).get("trgtUserId").toString();
//				
//				if(resultMap2.containsKey(qustTypeCdMid)){
//
//					resultMap2.put(qustTypeCdMid, Integer.parseInt(resultMap2.get(qustTypeCdMid).toString()) 
//					+ Integer.parseInt(params.get(i).get("indc").toString()));
//					
//				} else {
//					resultMap2.put(qustTypeCdMid, params.get(i).get("indc"));
//					
//				}
//			}
//			
//			log.info("jcw resultMap 2 :: {} ", resultMap2);
//		}
		
//		// 여러 사람 중분류 값 (List)
//		{
//			List<Map<String, Object>> ListData = new ArrayList<Map<String, Object>>();
//			Map<String, Object> resultMap3 = new HashMap<String, Object>();
//			
//			String srvyNo = null;
//			String socialPerId = null;
//			
//			for(int i=0; i<params.size(); i++){
//				
//				if (params.get(i).get("srvyNo").equals(srvyNo) && params.get(i).get("socialPerId").equals(socialPerId)) {
//					// data group by 로 setting
//				} else {
//					// List.add 후 data group by 로 setting
//				}
//				
//				
//			}
//			
//			log.info("jcw resultMap 3 :: {} ", resultMap3);
//		}
						
		return smlAvgIdx;
	}
	
}
