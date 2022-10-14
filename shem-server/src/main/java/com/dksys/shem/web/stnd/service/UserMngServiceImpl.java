package com.dksys.shem.web.stnd.service;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;

import com.dksys.shem.exception.BizException;

@Service("userMngService")
public class UserMngServiceImpl implements UserMngService
{
	private final Logger log = LogManager.getLogger(this.getClass());
			
	@Resource(name="sqlSessionTemplate")
	private SqlSessionTemplate dao;
	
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
    	int saveCnt = 0;
    	saveCnt += dao.update("stnd.userMng.savePwInit", params);
    	
    	if(saveCnt == 0) {
    		throw new BizException("ECOM999", new String[] {"초기화 실패하였습니다"});
    	}
    	
    }
}
