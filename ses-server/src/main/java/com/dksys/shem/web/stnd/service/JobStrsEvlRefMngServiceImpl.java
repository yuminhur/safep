package com.dksys.shem.web.stnd.service;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;

@Service("jobStrsEvlRefMngService")
public class JobStrsEvlRefMngServiceImpl implements JobStrsEvlRefMngService
{
   @Resource(name="sqlSessionTemplate")
   private SqlSessionTemplate dao;
   
   //참고치기본 조회	
   public List<Map<String, Object>> searchRefBaseList(Map<String, Object> params)
   {  
      List<Map<String, Object>> refBaseList = dao.selectList("stnd.jobStrsEvlRefMng.searchRefBaseList", params);
      
      return refBaseList;
   }
   
   //질문유형그룹 조회
   public List<Map<String,Object>> searchQustTypeGrpList(Map<String, Object> params)
   {
	   List<Map<String, Object>> qustTypeGrpList = dao.selectList("stnd.jobStrsEvlRefMng.searchQustTypeGrpList", params);
	   
	   return qustTypeGrpList;
   }
   
   //참고치상세 조회
   public List<Map<String, Object>> searchRefDetlList(Map<String, Object> params)
   {
	   List<Map<String, Object>> refDetlList = dao.selectList("stnd.jobStrsEvlRefMng.searchRefDetlList", params);
	   
	   return refDetlList;
   }
 }
