package com.dksys.shem.web.stnd.service;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dksys.shem.exception.BizException;

@Service("jobStrsEvlRefMngService")
public class JobStrsEvlRefMngServiceImpl implements JobStrsEvlRefMngService
{
   @Resource(name="sqlSessionTemplate")
   private SqlSessionTemplate dao;
   private final Logger log = LogManager.getLogger(this.getClass());  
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
	   
	   if(refDetlList.size()==0) {
		   
	   }
	   return refDetlList;
   }
   
   //참고치기본 저장
   @Transactional
   public void saveRefBaseList(Map<String, Object> params) throws BizException
   {  
      int saveCnt = 0;
      
      List<Map<String, Object>> selectList = (List<Map<String, Object>>) params.get("selectList");
      List<Map<String, Object>> deleteList = (List<Map<String, Object>>) params.get("deleteList");
      
      for(Map<String, Object> info : selectList) 
      {
    	  if(info.get("crud").equals("U")) 
    	  {
    		  saveCnt += this.updateRefBaseData(info);
    	  }else if(info.get("crud").equals("C")) 
    	  {
    		  saveCnt += this.insertRsltSrchAuthData(info);
    	  }
      }
      for(Map<String, Object> info : deleteList) 
      {
    	  saveCnt += this.deleteRefBaseList(info);
      }

	  if ( saveCnt == 0 )
	  {
	     throw new BizException("ECOM999", new String[]{"저장 실패하였습니다"});
      }
   }
   private int insertRsltSrchAuthData(Map<String, Object> info) throws BizException
   {
	   int cnt     = 0;
	   int saveCnt = 0;
	   cnt = dao.selectOne("stnd.jobStrsEvlRefMng.searchBaseListCnt", info);
	   if(cnt == 0 ) 
	   {
		   saveCnt +=dao.insert("stnd.jobStrsEvlRefMng.insertRefBaseList", info);
	   }
	   return saveCnt;
   }
   //참고치기본 delete
   private int deleteRefBaseList(Map<String, Object> info) throws BizException
   {
      int saveCnt = 0;

      saveCnt += dao.update("stnd.jobStrsEvlRefMng.deleteRefBaseList", info);
 
	  return saveCnt;
   }
	//참고치기본 update
	private int updateRefBaseData(Map<String, Object> info) throws BizException
	{
		int saveCnt = 0;

		saveCnt += dao.update("stnd.jobStrsEvlRefMng.updateRefBaseData", info);
    
		return saveCnt;
	}
	//참고치상세 저장
    @Transactional
    public void saveRefDetlList(Map<String, Object> params) throws BizException
    {  
       int saveCnt = 0;
       
       List<Map<String, Object>> refDetlList = (List<Map<String, Object>>) params.get("refDetlList");
       Object refNo = params.get("refNo");
       
       int cnt = 0;
       cnt = dao.selectOne("stnd.jobStrsEvlRefMng.searchDetlCnt", params);
       
       for(Map<String, Object> refDetlMaster : refDetlList) 
       {
    	   List<Map<String, Object>> valueList = (List<Map<String, Object>>) refDetlMaster.get("valueList");
    	   for(Map<String, Object> info : valueList)
    	   {
    		   if(cnt == 0)
    		   {
    			   info.put("refNo", refDetlMaster.get("refNo"));
    			   info.put("qustTypeGrpNo", refDetlMaster.get("qustTypeGrpNo"));
    			   saveCnt += dao.insert("stnd.jobStrsEvlRefMng.insertRefDetlData", info);
    		   }
    		   else {
    			   info.put("refNo", refDetlMaster.get("refNo"));
    			   info.put("qustTypeGrpNo", refDetlMaster.get("qustTypeGrpNo"));
    			   saveCnt += dao.insert("stnd.jobStrsEvlRefMng.updateRefDetlData", info);
    		   }
    		   
    	   }
       }

	   if ( saveCnt == 0 )
	   {
	      throw new BizException("ECOM999", new String[]{"저장 실패하였습니다"});
       }
    }
   
   
 }
