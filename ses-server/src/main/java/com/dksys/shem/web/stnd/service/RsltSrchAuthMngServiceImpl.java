package com.dksys.shem.web.stnd.service;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;

import com.dksys.shem.exception.BizException;

@Service("rsltSrchAuthMngService")
public class RsltSrchAuthMngServiceImpl implements RsltSrchAuthMngService
{
   @Resource(name="sqlSessionTemplate")
   private SqlSessionTemplate dao;
   
   //결과조회권한 조회	
   public List<Map<String, Object>> searchRsltSrchAuthList(Map<String, Object> params)
   {  
      List<Map<String, Object>> rsltSrchAuthList = dao.selectList("stnd.rsltSrchAuthMng.searchRsltSrchAuthList", params);
      
      return rsltSrchAuthList;
   }
   //결과조회권한 cnt
   public int searchRsltSrchAuthTotalCount(Map<String, Object> params) throws BizException
   {
      return dao.selectOne("stnd.rsltSrchAuthMng.searchRsltSrchAuthTotalCount", params);
   }

}
