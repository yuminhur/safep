package com.dongkuk.eim.web.stnd.service;

import com.dongkuk.eim.exception.BizException;

import java.util.List;
import java.util.Map;

public interface CommonCodeService {

	public List<Map<String, Object>> getParentCodeList(Map<String, Object> params) throws BizException;

	public List<Map<String, Object>> getCodeList(Map<String, Object> params) throws BizException;

	public List<Map<String, Object>> getCodeListAll(Map<String, Object> params) throws BizException;

	// 공통_코드_관리 중복 체크 : cmonCdGrp
	int chkDupSaveBase(Map<String, Object> params) throws BizException;

	// 공통_코드_관리 저장 : cmonCdGrp
	void saveParentCodeList(List<Map<String, Object>> params) throws BizException;

//	// 공통_코드_관리 저장 : cmonCdGrp insert
//	void insertCmonCdGrpList(Map<String, Object> params) throws BizException;
//	
//	// 공통_코드_관리 저장 : cmonCdGrp update
//	void updateCmonCdGrpList(Map<String, Object> params) throws BizException;
//	
//	// 공통_코드_관리 저장 : cmonCdGrp delete
//	void deleteCmonCdGrpList(Map<String, Object> params) throws BizException;


	// 공통_코드_관리 중복 체크 : cmonCdSpec
	int chkDupSaveDetl(Map<String, Object> params) throws BizException;

	// 공통_코드_관리 저장 : cmonCdSpec
	void saveCmonCdSpecList(List<Map<String, Object>> params) throws BizException;

//	// 공통_코드_관리 저장 : cmonCdSpec insert
//	void insertCmonCdSpecList(Map<String, Object> params) throws BizException;
//	
//	// 공통_코드_관리 저장 : cmonCdSpec update
//	void updateCmonCdSpecList(Map<String, Object> params) throws BizException;
//	
//	// 공통_코드_관리 저장 : cmonCdSpec delete
//	void deleteCmonCdSpecList(Map<String, Object> params) throws BizException;

}
