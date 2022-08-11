package com.dksys.shem.web.rprt.service;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;

import com.dksys.shem.exception.BizException;

@Service("workCharEvlRprtService")
public class WorkCharEvlRprtServiceImpl implements WorkCharEvlRprtService
{
   @Resource(name="sqlSessionTemplate")
   private SqlSessionTemplate dao;
   
   //안전특성리포트 조회	
   public List<Map<String, Object>> searchWorkCharRprtList(Map<String, Object> params)
   {  
      List<Map<String, Object>> workCharRprtList = dao.selectList("rprt.workCharEvlRprt.searchWorkCharRprtList", params);
      
      return workCharRprtList;
   }
   //안전특성리포트 조회 cnt
   public int searchWorkCharRprtTotalCount(Map<String, Object> params) throws BizException
   {
      return dao.selectOne("rprt.workCharEvlRprt.searchWorkCharRprtTotalCount", params);
   }

}
