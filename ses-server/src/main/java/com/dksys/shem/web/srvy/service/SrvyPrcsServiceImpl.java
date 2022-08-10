package com.dksys.shem.web.srvy.service;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.annotation.Resource;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dksys.shem.exception.BizException;
import com.dksys.shem.web.cmon.service.WorkCharEvlAnalService;

@Service("srvyPrcsService")
public class SrvyPrcsServiceImpl implements SrvyPrcsService
{
	private final Logger log = LogManager.getLogger(this.getClass());
	
	 @Resource(name="sqlSessionTemplate")
	 private SqlSessionTemplate dao;
	 
	 @Autowired
	 private WorkCharEvlAnalService workCharEvlAnalService;

	 //질문_정보_조회(질문_유형, 질문, 보기)
	 public List<Map<String, Object>> searchQustList(Map<String, Object> params) {

		 //질문_유형_코드_리스트_조회
		 List<Map<String, Object>> qustTypeList = dao.selectList("srvy.srvyPrcs.searchQustTypeList", params);	

		 //질문_리스트_조회
		 List<Map<String, Object>> searchQustList = dao.selectList("srvy.srvyPrcs.searchQustList", params);	

		 // 보기리스트 
		 List<Map<String, Object>> searchExamList = dao.selectList("srvy.srvyPrcs.searchExamList", params);	

		 for ( Map<String, Object> qustType : qustTypeList )
		 {
			 List<Map<String, Object>> qustTypeQustList = searchQustList.stream().filter(qust -> qust.get("qustTypeCd").equals(qustType.get("qustTypeCd"))).collect(Collectors.toList());
			 
			 //질문 순차 섞기
			 log.debug("params.get(\"qustSeqYn\")"+params.get("qustSeqYn"));
			
			 if(params.get("qustSeqYn").equals("Y")) {
				 Collections.shuffle(qustTypeQustList);
				 qustType.put("questList", qustTypeQustList);
			 } else {
				 qustType.put("questList", qustTypeQustList);
			 }
			 
			 for ( Map<String, Object> qustTypeQust : qustTypeQustList )
			 {
				 List<Map<String, Object>> examList = searchExamList.stream().filter(exam -> exam.get("examTypeNo").equals(qustTypeQust.get("examTypeNo"))).collect(Collectors.toList());
				 qustTypeQust.put("examList", examList);
			 }
		 }
		 
		 return qustTypeList;
	 }
	    
	 public void saveEvlRslt(Map<String, Object> params) throws BizException {
		 
		 this.insertEvlRslt(params);
		 
		 this.insertWorkCharEvlRslt(params);
	 }

	 private void insertEvlRslt(Map<String, Object> params) throws BizException
	 {
		 int saveCnt = 0;

		 List<Map<String, Object>> ansrData = (List<Map<String, Object>>) params.get("ansrList");
	    	
		 for (Map<String, Object> info : ansrData) {
			 saveCnt += dao.insert("srvy.srvyPrcs.insertAnsrHist", info);
		 }
		 
		 if ( saveCnt != 0 ) {
			 Map<String, Object> srvyInfo = (Map<String, Object>)params.get("srvyInfo");

			 srvyInfo.put("trgtUserId", ansrData.get(0).get("userId"));
			 saveCnt += dao.update("srvy.srvyPrcs.updateSrvyTrgt", srvyInfo);
		 }
	    		
		 if ( saveCnt == 0 ) {
			 throw new BizException("ECOM999", new String[]{"설문 저장이 실패하였습니다."});
		 }
	 }
	 
	 private void insertWorkCharEvlRslt(Map<String, Object> params) throws BizException
	 {
		 Map<String, Object> map = (Map<String, Object>)params.get("srvyInfo");
		 String srvyNo     = String.valueOf(map.get("srvyNo"));
		 String srvyRd     = String.valueOf(map.get("srvyRd"));
		 String trgtUserId = String.valueOf(map.get("trgtUserId"));
            
		 workCharEvlAnalService.saveWorkCharEvlRsltTdo(srvyNo, srvyRd, trgtUserId);
	 }
}
