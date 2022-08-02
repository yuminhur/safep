package com.dksys.shem.web.srvy.service;

import java.util.Map;

import javax.annotation.Resource;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service("srvyGuideService")
public class SrvyGuideServiceImpl implements SrvyGuideService
{
	 @Resource(name="sqlSessionTemplate")
	    private SqlSessionTemplate dao;

	  // 설문_정보_조회
	    public Map<String, Object> searchSrvyInfo(Map<String, Object> params) {
	    	return  dao.selectOne("srvy.srvyGuide.searchSrvyInfo", params);
	    	
	    }


}
