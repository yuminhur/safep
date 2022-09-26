package com.dksys.shem.web.stnd.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dksys.shem.exception.BizException;
import com.dksys.shem.util.GEUtil;
import com.dksys.shem.web.cmon.service.NotiService;
import com.dksys.shem.web.cmon.vo.NotiVO;

@Service("evlExecStatService")
public class EvlExecStatServiceImpl implements EvlExecStatService
{
   private final Logger log = LogManager.getLogger(this.getClass());	
   @Resource(name="sqlSessionTemplate")
   private SqlSessionTemplate dao;
   
   @Autowired
   private NotiService notiService;
   
   //평가실시현황 조회		
   public List<Map<String, Object>> searchEvlExecStat(Map<String, Object> params)
   {  
      List<Map<String, Object>> evlExecStatList = dao.selectList("stnd.evlExecStat.searchEvlExecStat", params);
      
      return evlExecStatList;
   }
   
   //평가실시현황 cnt
   public int searchEvlExecStatTotalCount(Map<String, Object> params) throws BizException
   {
      return dao.selectOne("stnd.evlExecStat.searchEvlExecStatTotalCount", params);
   }
   
   //평가실시현황상세 조회		
   public List<Map<String, Object>> searchEvlExecDetl(Map<String, Object> params)
   {  
      List<Map<String, Object>> evlExecDetlList = dao.selectList("stnd.evlExecStat.searchEvlExecDetl", params);
      
      return evlExecDetlList;
   }
   
   //펼가실시이력 알림 보내기
   public void saveNoti(Map<String, Object> params) throws BizException {
	   
	   int saveCnt = 0;
	   saveCnt += dao.insert("stnd.evlExecStat.insertNotiHist", params);
	   
	   Map<String, String> test = new HashMap<>();
	   test.put("USER_NM", "테스트님");
	   test.put("SRVY_TERM_FR", "테스트님");
	   test.put("SRVY_TERM_TO", "테스트님");
	   test.put("SRVY_NM", "테스트님");
	   		
	   NotiVO notiVO = new NotiVO();
	   notiVO.setNotiDivCd(NotiService.EVL_INCPL);
	   notiVO.setNotiTypeCd("MAIL");
	   notiVO.setTrgtUserId("jaehyun.kim.ptn");
	   notiVO.setCreatUserId(GEUtil.getSessionUserId());
	   notiVO.setUpdateUserId(GEUtil.getSessionUserId());
	   notiVO.setParams(test);
		
	   notiService.sendMail(notiVO);
		
	   if ( saveCnt == 0 ) {
		   throw new BizException("ECOM999", new String[]{"설문 저장이 실패하였습니다."});
	   }
   }
   
   private void insertNotiHist(Map<String, Object> params) throws BizException{
	   int saveCnt = 0;
	   
	   
   }
}
