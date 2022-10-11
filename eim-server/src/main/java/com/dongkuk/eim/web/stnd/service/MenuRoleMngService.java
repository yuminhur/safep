package com.dongkuk.eim.web.stnd.service;

import java.util.List;
import java.util.Map;

import com.dongkuk.eim.exception.BizException;

public interface MenuRoleMngService
{
	//메뉴기본목록 조회
	List<Map<String, Object>> searchMenuBaseList(Map<String, Object> params) throws BizException;

	//메뉴역할목록 조회
	List<Map<String, Object>> searchMenuRoleList(Map<String, Object> params) throws BizException;
	
	//역할코드목록 조회
	List<Map<String, Object>> searchRoleCdList(Map<String, Object> params) throws BizException;
	
	//메뉴역할 저장
	public void saveMenuRoleList(Map<String, Object> params) throws BizException;
}
