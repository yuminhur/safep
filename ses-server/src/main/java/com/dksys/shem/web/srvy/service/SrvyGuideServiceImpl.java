package com.dksys.shem.web.srvy.service;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;

 
@Service("srvyGuideService")
public class SrvyGuideServiceImpl implements SrvyGuideService
{
	 @Resource(name="sqlSessionTemplate")
	    private SqlSessionTemplate dao;

	    //설문_정보_조회
	    public Map<String, Object> searchSrvyInfo(Map<String, Object> params) {
	    	return  dao.selectOne("srvy.srvyGuide.searchSrvyInfo", params);
	    	
	    }
	    
	    //최신 설문 정보 
	    public List<Map<String, Object>> getNewSrvyInfoList(Map<String, Object> params)  {
	    	//return  dao.selectList("srvy.srvyGuide.getNewSrvyInfoList", params);
	    	
	    	List<Map<String, Object>> newSrvyInfoList = dao.selectList("srvy.srvyGuide.getNewSrvyInfoList", params);
	        
	        return newSrvyInfoList;
	        
	        
	    	
	    }
		
}
