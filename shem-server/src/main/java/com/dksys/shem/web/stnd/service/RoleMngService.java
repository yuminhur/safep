package com.dksys.shem.web.stnd.service;

import java.util.List;
import java.util.Map;

import com.dksys.shem.exception.BizException;

public interface RoleMngService
{
	// 역할_관리 조회 : roleBase
	List<Map<String, Object>> searchRoleBaseList(Map<String, Object> params) throws BizException;
	
	// 역할_관리 중복 체크 : roleBase
	int chkDupSaveBase(Map<String, Object> params) throws BizException;

	// 역할_관리 저장 : roleBase insert
	void insertRoleBaseList(Map<String, Object> params) throws BizException;
	
	// 역할_관리 저장 : roleBase update
	void updateRoleBaseList(Map<String, Object> params) throws BizException;
	
	// 역할_관리 저장 : roleBase delete
	void deleteRoleBaseList(Map<String, Object> params) throws BizException;
	
}
