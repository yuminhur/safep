package com.dksys.shem.web.cmon.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;

import com.dksys.shem.exception.BizException;
import com.dksys.shem.util.EncryptUtil;
import com.dksys.shem.util.XUtil;
import com.dksys.shem.web.cmon.vo.NotiVO;

@Service("notiService")
public class NotiServiceImpl implements NotiService
{
	@Resource(name="sqlSessionTemplate")
	private SqlSessionTemplate dao;
	
	private final Logger log = LogManager.getLogger(this.getClass());
	
	public void sendMail(NotiVO notiVO) throws BizException
	{
		this.validation(notiVO);
		
		this.selectTmplInfo(notiVO);
		
		this.setTitle(notiVO);
		
		this.setContent(notiVO);
		
		this.saveTbShemNoti(notiVO);
	}
		
	private void validation(NotiVO notiVO) throws BizException
	{
		if ( XUtil.isEmpty(notiVO.getTrgtUserId()) ) {
			throw new BizException("ECOM999", new String[] {"알림대상자ID가 없습니다."});
		}
		
		if ( XUtil.isEmpty(notiVO.getNotiTypeCd()) ) {
			throw new BizException("ECOM999", new String[] {"알림유형코드가 없습니다."});	// 메일,봇,알림톡
		}
		
		if ( XUtil.isEmpty(notiVO.getNotiDivCd()) ) {
			throw new BizException("ECOM999", new String[] {"알림구분코드가 없습니다."});	// 알림템플릿 종류
		}
		
		if ( notiVO.getParams() == null || notiVO.getParams().isEmpty() ) {
			throw new BizException("ECOM999", new String[] {"파라미터가 없습니다."});
		}
		
		notiVO.setSysDivCd("SES");
	}
	
	private Map<String, String> selectTmplInfo(NotiVO notiVO) throws BizException
	{	
		List<Map<String, String>> mailTmplList = dao.selectList("noti.selectTmplInfo", notiVO);
		Map<String, String> mailTmpl = mailTmplList.get(0);
		log.info("noti : {}", mailTmpl);
		if ( mailTmpl == null || mailTmpl.isEmpty() )
		{
			throw new BizException("ECOM999", new String[] {"알림구분코드[" + notiVO.getNotiDivCd() + "]에 대한 메일 형식이 없습니다."});
		}
		else
		{
			if ( XUtil.isEmpty(mailTmpl.get("tmplCntn")) ) {
				throw new BizException("ECOM999", new String[] {"알림유형코드가 없습니다."});
			} else {
				notiVO.setTmplTitl(mailTmpl.get("tmplTitl"));
				notiVO.setTmplCntn(mailTmpl.get("tmplCntn"));
				
				if ( "MAIL".equals(notiVO.getNotiTypeCd()) ) {
					notiVO.setTrgtCntc(mailTmpl.get("email"));
				} else if ( "SMS" .equals(notiVO.getNotiTypeCd()) ||
						    "TALK".equals(notiVO.getNotiTypeCd()) ||
						    "BOT" .equals(notiVO.getNotiTypeCd())  ) {
					notiVO.setTrgtCntc(mailTmpl.get("mobileTel").replaceAll("-", ""));
				} else {
					throw new BizException("ECOM999", new String[] {"알림유형코드[" + notiVO.getNotiTypeCd() + "]은 알수 없습니다."});
				}
			}
		}
		
		return mailTmpl;
	}
	
	private void setTitle(NotiVO notiVO) throws BizException
	{
		String notiType = "MAIL";
		String jobDivCd = "2";
		
		if ( NotiService.EVL_INCPL.equals(notiVO.getNotiDivCd()) && notiType.equals(notiVO.getNotiTypeCd()) && jobDivCd.equals(notiVO.getJobDivCd()) )
		{
			notiVO.setTmplTitl(notiVO.getTmplTitl() + " (기한 : 11월 04일 限) ");
		}
	}
	
	private void setContent(NotiVO notiVO) throws BizException
	{
		int strtPos = -1;
		int endPos  = -1;
		String skey  = "";
		
		List<String> keyList = new ArrayList<>();
		
		do {
			
			strtPos = notiVO.getTmplCntn().indexOf(":{", strtPos);
			endPos  = notiVO.getTmplCntn().indexOf("}", strtPos);
			skey    = notiVO.getTmplCntn().substring(strtPos + 2, endPos);
			if ( strtPos > -1 ) {
				keyList.add(skey);
				strtPos = endPos;
			} else {
				break;
			}
			
		} while ( strtPos > -1 );
		
		String tmplCntn = notiVO.getTmplCntn();
		for ( String key : keyList )
		{
			if ( !notiVO.getParams().containsKey(key) && !"LINK".equals(key) ) {
				throw new BizException("ECOM999", new String[] {"파라미터에 [" + key + "]가 없습니다."});
			} else {
				String strKey = ":\\{" + key + "\\}";
				String val = "";
				if ( "LINK".equals(key) ) {
					String encUserId = "";
					try {
						encUserId = EncryptUtil.get3DESEncrypt(notiVO.getTrgtUserId());
					} catch ( Exception e ) {
						e.printStackTrace();
					}
					val = "<a href=\"https://she.dongkuk.com/home/" + encUserId + "\">(설문하기)</a>";
				} else {
					val = notiVO.getParams().get(key);
				}
				
				tmplCntn = tmplCntn.replaceAll(strKey, val);
			}
		}
		
		notiVO.setTmplCntn(tmplCntn);
	}
	
	private void saveTbShemNoti(NotiVO notiVO) throws BizException
	{
		dao.insert("noti.insertTbShemNoti", notiVO);
	}
}
