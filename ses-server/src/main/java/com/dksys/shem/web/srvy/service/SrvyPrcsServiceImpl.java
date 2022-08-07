package com.dksys.shem.web.srvy.service;

import java.util.ArrayList;
import java.util.HashMap;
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
    			qustType.put("questList", qustTypeQustList);
    			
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
	    	
	    	List<Map<String, String>> ansrData = (List<Map<String, String>>) params.get("ansrList");
	    	
	    	System.out.println("ansrData얌"+ansrData);	
//	    	for (Map<String, String> info : ansrData) {
//	    		saveCnt += dao.insert("svcStnd.dgem.dgemStndMng.insertTiDgemStnd", info);
//			}

	    	
	    	
	    	
	    	
	    }
}
