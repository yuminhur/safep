package com.dksys.shem.web.stnd.service;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;

import com.dksys.shem.exception.BizException;


@Service("srvyTrgtMngService")
public class SrvyTrgtMngServiceImpl implements SrvyTrgtMngService
{
	
   private final Logger log = LogManager.getLogger(this.getClass());
   @Resource(name="sqlSessionTemplate")
   private SqlSessionTemplate dao;
   
   //설문대상 기본 조회	
   public List<Map<String, Object>> searchSrvyTrgtBaseList(Map<String, Object> params)
   {  
      List<Map<String, Object>> srvyTrgtList = dao.selectList("stnd.srvyTrgtMng.searchSrvyTrgtBaseList", params);
      
      return srvyTrgtList;
   }
   
   //설문대상 기본 cnt
   public int searchSrvyTrgtBaseTotalCount(Map<String, Object> params) throws BizException
   {
      return dao.selectOne("stnd.srvyTrgtMng.searchSrvyTrgtBaseTotalCount", params);
   }
   
   //설문대상 상세 조회	
   public List<Map<String, Object>> searchSrvyTrgtDetlList(Map<String, Object> params)
   {  
      List<Map<String, Object>> srchRsltList = dao.selectList("stnd.srvyTrgtMng.searchSrvyTrgtDetlList", params);
      
      return srchRsltList;
   }
   
   //설문대상 상세 cnt
   public int searchSrvyTrgtDetlTotalCount(Map<String, Object> params) throws BizException
   {
      return dao.selectOne("stnd.srvyTrgtMng.searchSrvyTrgtDetlTotalCount", params);
   }

   //설문대상 저장
   public void saveSrvyTrgtData(Map<String, Object> params) throws BizException
   {
	  int saveCnt = 0;
	  
	  saveCnt += dao.insert("stnd.srvyTrgtMng.saveSrvyTrgtData", params);
	  
	  if ( saveCnt == 0 )
	  {
	     throw new BizException("ECOM999", new String[]{"저장 실패하였습니다"});
      }
   }
   //설문대상 삭제
   public void deleteSrvyTrgtData(Map<String, Object> params) throws BizException
   {
	  int saveCnt = 0;
	  
	  List<Map<String, Object>> srvyTrgtData = (List<Map<String, Object>>) params.get("selectedData");
	    for (Map<String, Object> info : srvyTrgtData) 
		  {
	    	  info.put("srvyNo", params.get("srvyNo"));
			  saveCnt += dao.update("stnd.srvyTrgtMng.deleteSrvyTrgtData", info);
		  }
	  
	  if ( saveCnt == 0 )
	  {
	     throw new BizException("ECOM999", new String[]{"저장 실패하였습니다"});
      }
   }
}
