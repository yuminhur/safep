package com.dksys.shem.web.stnd.service;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;

import com.dksys.shem.api.domain.SessionVO;
import com.dksys.shem.util.GEUtil;
import com.dksys.shem.util.XUtil;

@Service("qustMngService")
public class QustMngServiceImpl implements QustMngService 
{
	private final Logger log = LogManager.getLogger(this.getClass());
	
	@Resource(name="sqlSessionTemplate")
	private SqlSessionTemplate dao;
	
	public String searchQustChngAvailYn(Map<String, String> params)
	{
		return dao.selectOne("stnd.qustMng.searchQustChngAvailYn", params);
	}
	
	public List<Map<String, String>> searchQustTypeGrp(Map<String, String> params)
	{
		return dao.selectList("stnd.qustMng.searchQustTypeGrp", params);
	}
	
	public List<Map<String, String>> searchQustType(Map<String, String> params)
	{
		return dao.selectList("stnd.qustMng.searchQustType", params);
	}
	
	public List<Map<String, String>> searchQust(Map<String, String> params)
	{
		return dao.selectList("stnd.qustMng.searchQust", params);
	}
	
	public List<Map<String, String>> searchExam(Map<String, String> params)
	{
		return dao.selectList("stnd.qustMng.searchExam", params);
	}
	
	public void insertQustBase(Map<String, Object> params)
	{
		List<Map<String, Object>> qustTypeList = (List<Map<String, Object>>) params.get("qustTypeList");
			
		for ( Map<String, Object> qustType : qustTypeList )
		{
			List<Map<String, String>> qustList = (List<Map<String, String>>) qustType.get("qustList");
			List<Map<String, String>> delList  = (List<Map<String, String>>) qustType.get("delList");
			
			insertQustBase(qustList);
			updateQustBaseDelYn(delList);
		}
	}
	
	private void insertQustBase(List<Map<String, String>> params)
	{
		if ( params != null )
		{
			for ( Map<String, String> param : params )
			{
				if ( XUtil.isEmpty(String.valueOf(param.get("qustNo"))) )
				{
					dao.insert("stnd.qustMng.insertQustBase", param);
				}
				else
				{
					dao.insert("stnd.qustMng.updateQustBase", param);
				}
			}
		}
	}
	
	private void updateQustBaseDelYn(List<Map<String, String>> params)
	{
		if ( params != null )
		{
			for ( Map<String, String> param : params )
			{
				if ( !XUtil.isEmpty(String.valueOf(param.get("qustNo"))) )
				{
					dao.update("stnd.qustMng.updateQustBaseDelYn", param);
				}
			}
		}
	}
}
