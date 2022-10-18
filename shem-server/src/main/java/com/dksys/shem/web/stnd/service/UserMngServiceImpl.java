package com.dksys.shem.web.stnd.service;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dksys.shem.exception.BizException;

@Service("userMngService")
public class UserMngServiceImpl implements UserMngService
{
	private final Logger log = LogManager.getLogger(this.getClass());
	

	@Resource(name="sqlSessionTemplate")
	private SqlSessionTemplate dao;
	@Resource(name="insaSqlSessionTemplate")
    private SqlSessionTemplate insaDao;		
	
	
	//사용자목록 조회
	public List<Map<String, Object>> searchUserList(Map<String, Object> params) throws BizException
	{
		return dao.selectList("stnd.userMng.searchUserList", params);
	}	
	
	//사용자목록 cnt
    public int searchUserListTotalCount(Map<String, Object> params) throws BizException
    {
       return dao.selectOne("stnd.userMng.searchUserListTotalCount", params);
    }
    //비밀번호초기화
    public void savePwInit(Map<String, Object> params) throws BizException
    {

    	log.debug("params얌"+params);
		List<Map<String, String>> result = insaDao.selectList("insa.searchOrgPerson", params);
    	
    	int saveCnt = 0;
    	params.put("loginPwd", result.get(0).get("loginPwd"));
    	log.debug("result얌"+result);  	
    	saveCnt += dao.update("stnd.userMng.savePwInit", params);
    }
}
