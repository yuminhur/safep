package com.dksys.shem.web.rprt.service;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;

import com.dksys.shem.exception.BizException;

@Service("jobStrsEvlRprtService")
public class JobStrsEvlRprtServiceImpl implements JobStrsEvlRprtService
{
   @Resource(name="sqlSessionTemplate")
   private SqlSessionTemplate dao;
   
   //직무스트레스리포트 조회	
   public List<Map<String, Object>> searchJobStrsRprtList(Map<String, Object> params)
   {  
      List<Map<String, Object>> jobStrsRprtList = dao.selectList("rprt.jobStrsEvlRprt.searchJobStrsRprtList", params);  
      return jobStrsRprtList;
   }
   //직무스트레스리포트 조회 cnt
   public int searchJobStrsRprtTotalCount(Map<String, Object> params) throws BizException
   {
      return dao.selectOne("rprt.jobStrsEvlRprt.searchJobStrsRprtTotalCount", params);
   }
}
