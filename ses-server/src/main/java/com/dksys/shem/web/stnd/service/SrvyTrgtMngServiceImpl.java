package com.dksys.shem.web.stnd.service;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;

import com.dksys.shem.exception.BizException;

@Service("srvyTrgtMngService")
public class SrvyTrgtMngServiceImpl implements SrvyTrgtMngService
{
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
      List<Map<String, Object>> srvyTrgtList = dao.selectList("stnd.srvyTrgtMng.searchSrvyTrgtDetlList", params);
      
      return srvyTrgtList;
   }
   
   //설문대상 상세 cnt
   public int searchSrvyTrgtDetlTotalCount(Map<String, Object> params) throws BizException
   {
      return dao.selectOne("stnd.srvyTrgtMng.searchSrvyTrgtDetlTotalCount", params);
   }
  
   //결과조회권한 저장
   public void saveSrvyTrgtData(Map<String, Object> params) throws BizException
   {
	  int saveCnt = 0;
	  
	  List<Map<String, Object>> srvyTrgtData = (List<Map<String, Object>>) params.get("selectedData");
	  
	  Object userId = params.get("userId");
	  
	  if(params.get("crud").equals("D"))
	  {
		  for (Map<String, Object> info : srvyTrgtData) 
		  {
			 info.put("userId", userId);
		     saveCnt += dao.update("stnd.srvyTrgtMng.deleteSrvyTrgtData", info);
		  }
	  }else if(params.get("crud").equals("C"))
	  {
		  for (Map<String, Object> info : srvyTrgtData) 
		  {
			 info.put("userId", userId);
		     //saveCnt += dao.delete("stnd.srvyTrgtMng.", info);
		  }
	  }else {
		  throw new BizException("ECOM999", new String[]{"저장 대상이 아닙니다"});
	  }  

	  if ( saveCnt == 0 )
	  {
	     throw new BizException("ECOM999", new String[]{"저장 실패하였습니다"});
      }
   }

}
