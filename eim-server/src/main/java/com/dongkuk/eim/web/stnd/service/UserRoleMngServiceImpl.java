package com.dongkuk.eim.web.stnd.service;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;

import com.dongkuk.eim.exception.BizException;

@Service("userRoleMngService")
public class UserRoleMngServiceImpl implements UserRoleMngService
{
	private final Logger log = LogManager.getLogger(this.getClass());
			
	@Resource(name="sqlSessionTemplate")
	private SqlSessionTemplate dao;
	
	//사용자기본목록 조회
	public List<Map<String, Object>> searchUserBaseList(Map<String, Object> params) throws BizException
	{
		return dao.selectList("stnd.userRoleMng.searchUserBaseList", params);
	}
	
	//사용자기본목록 cnt
    public int searchUserBaseTotalCount(Map<String, Object> params) throws BizException
    {
       return dao.selectOne("stnd.userRoleMng.searchUserBaseTotalCount", params);
    }
   	
	//사용자역할목록 조회
	public List<Map<String, Object>> searchUserRoleList(Map<String, Object> params) throws BizException
	{
		return dao.selectList("stnd.userRoleMng.searchUserRoleList", params);
	}
	
	//사용자역할목록 cnt
    public int searchUserRoleTotalCount(Map<String, Object> params) throws BizException
    {
       return dao.selectOne("stnd.userRoleMng.searchUserRoleTotalCount", params);
    }
	
	//역할코드목록 조회
	public List<Map<String, Object>> searchRoleCdList(Map<String, Object> params) throws BizException
	{
		return dao.selectList("stnd.userRoleMng.searchRoleCdList", params);
	}
	
	//사용자역할 저장
	public void saveUserRoleList(Map<String, Object> params) throws BizException
	{
		int saveCnt = 0;		
		List<Map<String, Object>> insertList = (List<Map<String, Object>>) params.get("insertList");

		
		
		for(Map<String, Object> info : insertList) {
			info.put("roleCd", params.get("roleCd"));
			
			if(info.get("crud").equals("C")) {
				log.debug("info얌"+info);
				List<Map<String, Object>> list = dao.selectList("stnd.userRoleMng.searchUserRoleListValue", info);
				log.debug("list얌"+list);
				if(list.isEmpty()) {
					saveCnt += dao.insert("stnd.userRoleMng.insertUserRoleList", info);
				}else {
					Map<String, Object> mpa = list.get(0);
			       throw new BizException("ECOM999", new String[]{"저장에 실패하였습니다\n"+mpa.get("userNm")+"("+mpa.get("userId")+")"+"님은 ["+mpa.get("roleNm")+"]권한이 등록되어 있습니다" });
				}
				
			}else if(info.get("crud").equals("D")) {
				saveCnt += dao.delete("stnd.userRoleMng.deleteUserRoleList", info);
			}				
		}
	    if ( saveCnt == 0 )
	    {
	       throw new BizException("ECOM999", new String[]{"권한 저장에 실패하였습니다"});
        }			
	}
	
}
