package com.dksys.shem.web.stnd.service;

import java.util.List;
import java.util.Map;

import com.dksys.shem.exception.BizException;

public interface JobStrsEvlRefMngService
{
    //설문대상 기본 조회	
	List<Map<String, Object>> searchRefBaseList(Map<String, Object> params) throws BizException;
	
	//질문유형그룹 조회
	List<Map<String, Object>> searchQustTypeGrpList(Map<String, Object> params) throws BizException;
	
	//참고치상세 조회
	List<Map<String, Object>> searchRefDetlList(Map<String, Object> params) throws BizException;
	
	//참고치기본 저장
	public void saveRefBaseList(Map<String, Object> params) throws BizException;

	//참고치상세 저장
	public void saveRefDetlList(Map<String, Object> params) throws BizException;
	
}
