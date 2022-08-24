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
   public List<Map<String, Object>> searchRsltSrchAuthBaseList(Map<String, Object> params)
   {  
      List<Map<String, Object>> rsltSrchAuthList = dao.selectList("stnd.rsltSrchAuthMng.searchRsltSrchAuthBaseList", params);
      
      return rsltSrchAuthList;
   }
   
   //결과조회권한 cnt
   public int searchRsltSrchAuthBaseTotalCount(Map<String, Object> params) throws BizException
   {
      return dao.selectOne("stnd.rsltSrchAuthMng.searchRsltSrchAuthBaseTotalCount", params);
   }
   
   //설문명 조회
   public List<Map<String, Object>> searchSrvyNm(Map<String, Object> params)
   {  
      List<Map<String, Object>> srvyNmList = dao.selectList("stnd.rsltSrchAuthMng.searchSrvyNm", params);
      
      return srvyNmList;
   }
   
   //결과조회권한 상세 조회
   public List<Map<String, Object>> searchRsltSrchAuthDetlList(Map<String, Object> params)
   {  
      List<Map<String, Object>> rsltSrchAuthList = dao.selectList("stnd.rsltSrchAuthMng.searchRsltSrchAuthDetlList", params);
      
      return rsltSrchAuthList;
   }
   
   //결과조회권한 상세 cnt 조회
   public int searchRsltSrchAuthDetlTotalCount(Map<String, Object> params) throws BizException
   {
      return dao.selectOne("stnd.rsltSrchAuthMng.searchRsltSrchAuthDetlTotalCount", params);
   }
   
   //결과조회권한 저장
   public void saveRsltSrchAuthData(Map<String, Object> params) throws BizException
   {
	  int saveCnt = 0;
	  if(params.get("crud").equals("D")) {
		  saveCnt += this.deleteRsltSrchAuthData(params);
	  }else {
		  saveCnt += this.insertRsltSrchAuthData(params);
	  }
	  if ( saveCnt == 0 )
	  {
	     throw new BizException("ECOM999", new String[]{"권한 저장에 실패하였습니다"});
      }
   }
   
   //결과조회권한 delete
   private int deleteRsltSrchAuthData(Map<String, Object> params) throws BizException
   {
      int saveCnt = 0;
		
	  List<Map<String, Object>> delList = (List<Map<String, Object>>) params.get("delList");
	  Object userId = params.get("userId");
	  	 for (Map<String, Object> info : delList) 
		 {
	        info.put("userId", userId);
		    saveCnt += dao.update("stnd.rsltSrchAuthMng.deleteRsltSrchAuthData", info);
		 }	    
	  return saveCnt;
   } 	
	 
   //결과조회권한 insert
   private int insertRsltSrchAuthData(Map<String, Object> params) throws BizException
   {
      int saveCnt = 0;

  	  List<Map<String, Object>> insertList = (List<Map<String, Object>>) params.get("insertList");
	  Object userId = params.get("userId");

	  	 for (Map<String, Object> info : insertList) 
		 {
	        info.put("userId", userId);
		    saveCnt += dao.update("stnd.rsltSrchAuthMng.insertRsltSrchAuthData", info);
		 }	  
	  	 
	  return saveCnt;
   }	
}
