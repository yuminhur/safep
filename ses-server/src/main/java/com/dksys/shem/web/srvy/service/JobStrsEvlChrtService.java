package com.dksys.shem.web.srvy.service;

import java.util.Map;

import com.dksys.shem.exception.BizException;

public interface JobStrsEvlChrtService
{
	
	// 직원 정보 조회
	Map<String, Object> searchTrgtUserInfo(Map<String, Object> params) throws BizException;
			
	// 직무_스트레스_평가_분석표 조회 :: 안전/불안전행동 지수, 등급, 주의력과의 관계
	Map<String, Object> searchBhvrIdx(Map<String, Object> params) throws BizException;
	
	// 직무_스트레스_평가_분석표 조회 :: 이탈행동 문항수 및 등급
	Map<String, Object> searchBrkIdx(Map<String, Object> params) throws BizException;
		
	// 직무_스트레스_평가_분석표 조회 :: 안전소양 지수, 합계, 등급
	Map<String, Object> searchKnlgIdx(Map<String, Object> params) throws BizException;
		
	// 직무_스트레스_평가_분석표 조회 :: 최근 3년 사고 경험 정도 (질문, 점수)
	Map<String, Object> searchAcdtDgr(Map<String, Object> params) throws BizException;
	
}
