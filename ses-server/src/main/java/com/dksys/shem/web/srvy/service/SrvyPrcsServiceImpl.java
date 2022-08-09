package com.dksys.shem.web.srvy.service;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.annotation.Resource;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;

import com.dksys.shem.exception.BizException;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service("srvyPrcsService")
public class SrvyPrcsServiceImpl implements SrvyPrcsService
{
	 @Resource(name="sqlSessionTemplate")
	    private SqlSessionTemplate dao;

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
    			System.out.println("params.get(\"qustSeqYn\")"+params.get("qustSeqYn"));
    			if(params.get("qustSeqYn").equals("Y")) {
    				Collections.shuffle(qustTypeQustList);
        			qustType.put("questList", qustTypeQustList);
    			}else {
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
	    
	    public void saveEvlRslt(Map<String, Object> params) throws BizException{
	    	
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
}
