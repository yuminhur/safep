package com.dksys.shem.web.srvy.service;

import java.util.Map;

import com.dksys.shem.exception.BizException;

public interface JobStrsEvlChrtService
{
	
	// 직무_스트레스_평가_분석표 조회
	Map<String, Object> searchJobStrsAnal(Map<String, Object> params) throws BizException;
	
}
