package com.dksys.shem.web.cmon.service;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

@Service("cmonService")
public class CmonServiceImpl implements CmonService {

    @Resource(name = "sqlSessionTemplate")
    private SqlSessionTemplate dao;

    public List<Map<String, String>> searchOrgTree(Map<String, String> params) {
        return dao.selectList("cmon.searchOrgTree", params);
    }

    public List<Map<String, String>> searchOrgPersonTree(Map<String, String> params) {
        return dao.selectList("cmon.searchOrgPersonTree", params);
    }

    public List<Map<String, String>> searchCmonCdList(Map<String, String> params) {
        return dao.selectList("cmon.searchCmonCdList", params);
    }

    
    public List<Map<String, String>> searchCheckCodeList(Map<String, String> params){
    	return dao.selectList("cmon.searchCheckCodeList", params);
    };
    
    
    
}
