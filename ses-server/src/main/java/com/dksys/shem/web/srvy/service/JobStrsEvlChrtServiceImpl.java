package com.dksys.shem.web.srvy.service;

import java.util.Map;

import javax.annotation.Resource;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;

import com.dksys.shem.exception.BizException;

@Service("JobStrsEvlChrtService")
public class JobStrsEvlChrtServiceImpl implements JobStrsEvlChrtService
{	
	private final Logger log = LogManager.getLogger(this.getClass());
			
	@Resource(name="sqlSessionTemplate")
	private SqlSessionTemplate dao;
	
	// 직무_스트레스_평가_분석표 조회
	public Map<String, Object> searchJobStrsAnal(Map<String, Object> params) throws BizException
	{
		return dao.selectOne("srvy.jobStrsEvlChrt.searchJobStrsAnal", params);
	}
	
}
