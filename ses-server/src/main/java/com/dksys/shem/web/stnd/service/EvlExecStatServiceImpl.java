package com.dksys.shem.web.stnd.service;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;

import com.dksys.shem.exception.BizException;

@Service("evlExecStatService")
public class EvlExecStatServiceImpl implements EvlExecStatService
{
   private final Logger log = LogManager.getLogger(this.getClass());	
   @Resource(name="sqlSessionTemplate")
   private SqlSessionTemplate dao;
   
   //평가실시현황 조회		
   public List<Map<String, Object>> searchEvlExecStat(Map<String, Object> params)
   {  
      List<Map<String, Object>> evlExecStatLsit = dao.selectList("stnd.evlExecStat.searchEvlExecStat", params);
      
      return evlExecStatLsit;
   }
   
   //평가실시현황 cnt
   public int searchEvlExecStatTotalCount(Map<String, Object> params) throws BizException
   {
      return dao.selectOne("stnd.evlExecStat.searchEvlExecStatTotalCount", params);
   }
   	
}
