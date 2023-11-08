package com.dksys.shem.web.srvy.service;

import com.dksys.shem.exception.BizException;
import lombok.extern.log4j.Log4j2;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Log4j2
@Service
public class SrvyPublicApiServiceImpl implements SrvyPublicApiService {

    @Resource(name = "sqlSessionTemplate")
    private SqlSessionTemplate dao;

    public int hasIncompleteSurveyForUser(String userId) throws BizException {
        return dao.selectOne("srvy.publicApi.hasIncompleteSurveyForUser", userId);
    }
  
    public String getComOrgId(String userId) throws BizException{
    	return dao.selectOne("srvy.publicApi.getComOrgId", userId);
    };
    
    

}
