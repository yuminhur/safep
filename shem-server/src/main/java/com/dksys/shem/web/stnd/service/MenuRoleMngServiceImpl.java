package com.dongkuk.eim.web.stnd.service;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;

import com.dongkuk.eim.exception.BizException;

@Service("MenuRoleMngService")
public class MenuRoleMngServiceImpl implements MenuRoleMngService
{
	private final Logger log = LogManager.getLogger(this.getClass());
			
	@Resource(name="sqlSessionTemplate")
	private SqlSessionTemplate dao;
	
	//메뉴기본목록 조회
	public List<Map<String, Object>> searchMenuBaseList(Map<String, Object> params) throws BizException
	{
		return dao.selectList("stnd.menuRoleMng.searchMenuBaseList", params);
	}

	//메뉴역할목록 조회
	public List<Map<String, Object>> searchMenuRoleList(Map<String, Object> params) throws BizException
	{
		return dao.selectList("stnd.menuRoleMng.searchMenuRoleList", params);
	}
	//역할코드목록 조회
	public List<Map<String, Object>> searchRoleCdList(Map<String, Object> params) throws BizException
	{
		return dao.selectList("stnd.menuRoleMng.searchRoleCdList", params);
	}
	//메뉴역할 저장
	public void saveMenuRoleList(Map<String, Object> params) throws BizException
	{
		int saveCnt = 0;		
		List<Map<String, Object>> insertList = (List<Map<String, Object>>) params.get("insertList");

		for(Map<String, Object> info : insertList) {
			info.put("roleCd", params.get("roleCd"));
			
			if(info.get("crud").equals("C")) {
				saveCnt += dao.insert("stnd.menuRoleMng.insertMenuRoleList", info);
			}else if(info.get("crud").equals("D")) {
				saveCnt += dao.delete("stnd.menuRoleMng.deleteMenuRoleList", info);
			}				
		}
	    if ( saveCnt == 0 )
	    {
	       throw new BizException("ECOM999", new String[]{"권한 저장에 실패하였습니다"});
        }			
	}
	
}
