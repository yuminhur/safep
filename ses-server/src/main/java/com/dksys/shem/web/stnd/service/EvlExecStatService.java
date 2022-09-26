package com.dksys.shem.web.stnd.service;

import java.util.List;
import java.util.Map;

import com.dksys.shem.exception.BizException;

public interface EvlExecStatService
{
    //평가실시현황 조회	
	List<Map<String, Object>> searchEvlExecStat(Map<String, Object> params) throws BizException;
	
	//평가실시현황 cnt 조회
	int searchEvlExecStatTotalCount(Map<String, Object> params) throws BizException;
	
	//평가실시현황상세 조회	
	List<Map<String, Object>> searchEvlExecDetl(Map<String, Object> params) throws BizException;

	public void saveNoti(Map<String, Object> params) throws BizException;
}
