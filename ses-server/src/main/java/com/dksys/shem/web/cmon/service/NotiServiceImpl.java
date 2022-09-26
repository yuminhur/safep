package com.dksys.shem.web.cmon.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mybatis.spring.SqlSessionTemplate;

import com.dksys.shem.web.cmon.vo.NotiVO;

public class NotiServiceImpl implements NotiService
{
	@Resource(name="sqlSessionTemplate")
	private SqlSessionTemplate dao;
	
	private final Logger log = LogManager.getLogger(this.getClass());
	
	public NotiVO makeMailContent(String tmplCd, Map<String, String> param)
	{
		Map<String, String> mailTmpl = dao.selectOne("noti.selectTmplInfo", tmplCd);
		
		String content = mailTmpl.get("tmplCntn");
		log.info("content: {}", content);
		int pos = -1;
		List<Integer> paramsIndexList = new ArrayList<>();
		
		do {
			pos = content.indexOf(":", pos);
			log.info("pos: {}", pos);
			if ( pos > -1 ) {
				paramsIndexList.add(pos);
				
			}
		} while ( pos > -1 );
		
		
		NotiVO notiVo = new NotiVO();
				
		return notiVo;		
	}
}
