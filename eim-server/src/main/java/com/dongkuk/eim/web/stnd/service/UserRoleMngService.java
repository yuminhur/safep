package com.dongkuk.eim.web.stnd.service;

import java.util.List;
import java.util.Map;

import com.dongkuk.eim.exception.BizException;

public interface UserRoleMngService
{
	//사용자기본목록 조회
	List<Map<String, Object>> searchUserBaseList(Map<String, Object> params) throws BizException;

	//사용자기본목록 cnt 조회
	int searchUserBaseTotalCount(Map<String, Object> params) throws BizException;
	
	//사용자역할목록 조회
	List<Map<String, Object>> searchUserRoleList(Map<String, Object> params) throws BizException;

	//사용자역할목록 cnt 조회
	int searchUserRoleTotalCount(Map<String, Object> params) throws BizException;
	
	//역할코드목록 조회
	List<Map<String, Object>> searchRoleCdList(Map<String, Object> params) throws BizException;
	
	//사용자역할 저장
	public void saveUserRoleList(Map<String, Object> params) throws BizException;
}
