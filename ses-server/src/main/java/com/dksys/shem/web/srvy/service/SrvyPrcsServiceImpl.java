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
import org.springframework.transaction.annotation.Transactional;

import com.dksys.shem.exception.BizException;
import com.dksys.shem.web.cmon.service.JobStrsEvlAnalService;
import com.dksys.shem.web.cmon.service.WorkCharEvlAnalService;

@Service("srvyPrcsService")
public class SrvyPrcsServiceImpl implements SrvyPrcsService
{
	private final Logger log = LogManager.getLogger(this.getClass());
	
	 @Resource(name="sqlSessionTemplate")
	 private SqlSessionTemplate dao;
	 
	 @Autowired
	 private WorkCharEvlAnalService workCharEvlAnalService; //분석표

	 //질문 조회
	 public List<Map<String, Object>> searchQustList(Map<String, Object> params) {

		 List<Map<String, Object>> qustTypeList   = dao.selectList("srvy.srvyPrcs.searchQustTypeList", params);	

		 List<Map<String, Object>> searchQustList = dao.selectList("srvy.srvyPrcs.searchQustList", params);	

		 List<Map<String, Object>> searchExamList = dao.selectList("srvy.srvyPrcs.searchExamList", params);	

		 for ( Map<String, Object> qustType : qustTypeList )
		 {
			 List<Map<String, Object>> qustTypeQustList = searchQustList.stream().filter(qust -> qust.get("qustTypeCd").equals(qustType.get("qustTypeCd"))).collect(Collectors.toList());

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
	    
	 //답 저장
	 @Transactional
	 public void saveEvlRslt(Map<String, Object> params) throws BizException {
		 
		 Map<String, Object> srvyInfo = (Map<String, Object>) params.get("srvyInfo");
		 
		 if(srvyInfo.get("srvyDivCd").equals("WORK_CHAR")) 
		 {
			 this.insertEvlRslt(params);
			 this.insertWorkCharEvlRslt(params);
		 }
		 else if(srvyInfo.get("srvyDivCd").equals("JOB_STRS")) 
		 {
			 this.insertEvlRslt(params);
			 this.insertJobStrsEvlRslt(params);
		 }else {
			 throw new BizException("EFIL001"); //파일 저장에 실패하였습니다.
		 }			 
	 }
	 
	 //답변_이력 insert, 설문_대상 update
	 private void insertEvlRslt(Map<String, Object> params) throws BizException
	 {
		 int saveCnt = 0;

		 List<Map<String, Object>> ansrData = (List<Map<String, Object>>) params.get("ansrList");
	    	
		 for (Map<String, Object> info : ansrData) {
			 saveCnt += dao.insert("srvy.srvyPrcs.insertAnsrHist", info);
		 }
		// log.debug("saveCnt_insertAnsrHist"+saveCnt);
		 if ( saveCnt != 0 ) {
			 Map<String, Object> srvyInfo = (Map<String, Object>)params.get("srvyInfo");

			 srvyInfo.put("trgtUserId", ansrData.get(0).get("userId"));
			 saveCnt += dao.update("srvy.srvyPrcs.updateSrvyTrgt", srvyInfo);
		 }
		// log.debug("saveCnt_updateSrvyTrgt"+saveCnt);
		 if ( saveCnt == 0 ) {
			 throw new BizException("ECOM999", new String[]{"설문 저장이 실패하였습니다."});
		 }
	 }
	 
	 //근로자 특성 평가 결과 insert
	 private void insertWorkCharEvlRslt(Map<String, Object> params) throws BizException
	 { 
		 Map<String, Object> map = (Map<String, Object>)params.get("srvyInfo");
		 String srvyNo     = String.valueOf(map.get("srvyNo"));
		 String srvyRd     = String.valueOf(map.get("srvyRd"));
		 String trgtUserId = String.valueOf(map.get("trgtUserId"));
		 String sexCd = String.valueOf(map.get("sexCd"));
		 
		 String comOrgId = String.valueOf(map.get("comOrgId"));
		 
		 workCharEvlAnalService.saveWorkCharEvlRsltTdo(srvyNo, srvyRd, trgtUserId, sexCd, comOrgId);
	 }	 
	 
	 @Autowired
	 private JobStrsEvlAnalService jobStrsEvlAnalService; //분석표
	 //직무 스트레스 평가 결과 insert
	 private void insertJobStrsEvlRslt(Map<String, Object> params) throws BizException
	 {
		 Map<String, Object> map = (Map<String, Object>)params.get("srvyInfo");
		 String srvyNo     = String.valueOf(map.get("srvyNo"));
		 String srvyRd     = String.valueOf(map.get("srvyRd"));
		 String trgtUserId = String.valueOf(map.get("trgtUserId"));
		 String sexCd = String.valueOf(map.get("sexCd"));
          
		 String comOrgId = String.valueOf(map.get("comOrgId"));
		 
		 
		 jobStrsEvlAnalService.saveJobStrsEvlRsltTdo(srvyNo, srvyRd, trgtUserId, sexCd, comOrgId);
	 }
}
