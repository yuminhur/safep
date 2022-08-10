package com.dksys.shem.web.srvy.service;

import java.util.List;
import java.util.Map;

import com.dksys.shem.exception.BizException;

public interface WorkCharEvlChrtService
{
	// 근로자_특성_평가_분석표 조회 :: 안전/불안전행동 지수, 등급, 주의력과의 관계
	Map<String, Object> searchBhvrIdx(Map<String, Object> params) throws BizException;
	
	// 근로자_특성_평가_분석표 조회 :: 이탈행동 문항수 및 등급
	Map<String, Object> searchBrkIdx(Map<String, Object> params) throws BizException;
		
	// 근로자_특성_평가_분석표 조회 :: 안전소양 지수, 합계, 등급
	Map<String, Object> searchKnlgIdx(Map<String, Object> params) throws BizException;
		
	// 근로자_특성_평가_분석표 조회 :: 최근 3년 사고 경험 정도 (질문, 점수)
	List<Map<String, Object>> searchAcdtDgr(Map<String, Object> params) throws BizException;
	
}
