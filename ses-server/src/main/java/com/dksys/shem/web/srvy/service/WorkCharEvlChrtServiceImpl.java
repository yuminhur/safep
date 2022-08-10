package com.dksys.shem.web.srvy.service;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;

import com.dksys.shem.exception.BizException;

@Service("WorkCharEvlChrtService")
public class WorkCharEvlChrtServiceImpl implements WorkCharEvlChrtService
{	
	private final Logger log = LogManager.getLogger(this.getClass());
			
	@Resource(name="sqlSessionTemplate")
	private SqlSessionTemplate dao;
	
	// 근로자_특성_평가_분석표 조회 :: 안전/불안전행동 지수, 등급, 주의력과의 관계
	public Map<String, Object> searchBhvrIdx(Map<String, Object> params) throws BizException
	{
		log.debug("params : {} ", params);
				
		return dao.selectOne("srvy.workCharEvlRsltSrch.searchBhvrIdx", params);
	}
	
	// 근로자_특성_평가_분석표 조회 :: 이탈행동 문항수 및 등급
	public Map<String, Object> searchBrkIdx(Map<String, Object> params) throws BizException
	{
		log.debug("params : {} ", params);
				
		return dao.selectOne("srvy.workCharEvlRsltSrch.searchBrkIdx", params);
	}
	
	// 근로자_특성_평가_분석표 조회 :: 안전소양 지수, 합계, 등급
	public Map<String, Object> searchKnlgIdx(Map<String, Object> params) throws BizException
	{
		log.debug("params : {} ", params);
		
		return dao.selectOne("srvy.workCharEvlRsltSrch.searchKnlgIdx", params);
	}
	
	// 근로자_특성_평가_분석표 조회 :: 최근 3년 사고 경험 정도 (질문, 점수)
	public List<Map<String, Object>> searchAcdtDgr(Map<String, Object> params) throws BizException
	{
		log.debug("params : {} ", params);
				
		return dao.selectList("srvy.workCharEvlRsltSrch.searchAcdtDgr", params);
	}
		
	
}
