package com.dongkuk.eim.web.stnd.service;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;

import com.dongkuk.eim.exception.BizException;

@Service("MenuMngService")
public class MenuMngServiceImpl implements MenuMngService
{
	private final Logger log = LogManager.getLogger(this.getClass());
			
	@Resource(name="sqlSessionTemplate")
	private SqlSessionTemplate dao;
	
	// 메뉴_관리 조회 : menuBase
	public List<Map<String, Object>> searchMenuBaseList(Map<String, Object> params) throws BizException
	{
		return dao.selectList("stnd.menuMng.searchMenuBaseList", params);
	}
	
	// 메뉴_관리 중복 체크 : menuBase
	public int chkDupSaveBase(Map<String, Object> params) 	throws BizException
	{
		return dao.selectOne("stnd.menuMng.chkDupSaveBase", params);
	}
	
	// 메뉴_관리 저장 : menuBase
	public void saveMenuBaseList(List<Map<String, Object>> params) throws BizException
	{
		for(int i = 0; i < params.size(); i++) {
					
			switch(String.valueOf(params.get(i).get("crud"))) {
				case "I":
					this.insertMenuBaseList(params.get(i));
				break;
				case "U":
					this.updateMenuBaseList(params.get(i));
				break;
//				case "D":
//					menuMngService.deleteMenuBaseList(params.get(i));
//				break;
			}
		}		
	}
	
	// 메뉴_관리 저장 : menuBase insert
	public void insertMenuBaseList(Map<String, Object> params) throws BizException
	{
		int cnt = 0;		
		cnt = dao.insert("stnd.menuMng.insertMenuBaseList", params);
		
		if(cnt == 0) {
			throw new BizException("ECOM999", new String[]{"그룹 코드 저장이 실패하였습니다."});
		}
	}
	
	// 메뉴_관리 저장 : menuBase update
	public void updateMenuBaseList(Map<String, Object> params) throws BizException
	{
		int cnt = 0;		
		cnt = dao.update("stnd.menuMng.updateMenuBaseList", params);
		
		if(cnt == 0) {
			throw new BizException("ECOM999", new String[]{"그룹 코드 수정이 실패하였습니다."});
		}
	}
	
	// 메뉴_관리 저장 : menuBase delete
	public void deleteMenuBaseList(Map<String, Object> params) throws BizException
	{
		int cnt = 0;		
		cnt = dao.update("stnd.menuMng.deleteMenuBaseList", params);
		
		if(cnt == 0) {
			throw new BizException("ECOM999", new String[]{"그룹 코드 삭제가 실패하였습니다."});
		}
	}
	
}
