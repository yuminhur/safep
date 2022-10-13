package com.dongkuk.eim.web.stnd.service;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;

import com.dongkuk.eim.exception.BizException;

@Service("RoleMngService")
public class RoleMngServiceImpl implements RoleMngService
{
	private final Logger log = LogManager.getLogger(this.getClass());
			
	@Resource(name="sqlSessionTemplate")
	private SqlSessionTemplate dao;
	
	// 역할_관리 조회 : roleBase
	public List<Map<String, Object>> searchRoleBaseList(Map<String, Object> params) throws BizException
	{
		return dao.selectList("stnd.roleMng.searchRoleBaseList", params);
	}
	
	// 역할_관리 중복 체크 : roleBase
	public int chkDupSaveBase(Map<String, Object> params) 	throws BizException
	{
		return dao.selectOne("stnd.roleMng.chkDupSaveBase", params);
	}
	
	// 역할_관리 저장 : roleBase
	public void saveRoleBaseList(List<Map<String, Object>> params) throws BizException
	{
		for(int i = 0; i < params.size(); i++) {
			
			switch(String.valueOf(params.get(i).get("crud"))) {
				case "I":
					this.insertRoleBaseList(params.get(i));
				break;
				case "U":
					this.updateRoleBaseList(params.get(i));
				break;
	//				case "D":
	//					roleMngService.deleteRoleBaseList(params.get(i));
	//				break;
			}
		}	
	}
	
	// 역할_관리 저장 : roleBase insert
	public void insertRoleBaseList(Map<String, Object> params) throws BizException
	{
		int cnt = 0;		
		cnt = dao.insert("stnd.roleMng.insertRoleBaseList", params);
		
		if(cnt == 0) {
			throw new BizException("ECOM999", new String[]{"그룹 코드 저장이 실패하였습니다."});
		}
	}
	
	// 역할_관리 저장 : roleBase update
	public void updateRoleBaseList(Map<String, Object> params) throws BizException
	{
		int cnt = 0;		
		cnt = dao.update("stnd.roleMng.updateRoleBaseList", params);
		
		if(cnt == 0) {
			throw new BizException("ECOM999", new String[]{"그룹 코드 수정이 실패하였습니다."});
		}
	}
	
	// 역할_관리 저장 : roleBase delete
	public void deleteRoleBaseList(Map<String, Object> params) throws BizException
	{
		int cnt = 0;		
		cnt = dao.update("stnd.roleMng.deleteRoleBaseList", params);
		
		if(cnt == 0) {
			throw new BizException("ECOM999", new String[]{"그룹 코드 삭제가 실패하였습니다."});
		}
	}
	
}
