package com.dksys.shem.web.rprt.service;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;

import com.dksys.shem.exception.BizException;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service("workCharEvlRprtService")
public class WorkCharEvlRprtServiceImpl implements WorkCharEvlRprtService
{
	 @Resource(name="sqlSessionTemplate")
     private SqlSessionTemplate dao;

	 public List<Map<String, Object>> searchWorkCharRprtList(Map<String, Object> params){
		 
		 List<Map<String, Object>> workCharRprtList = dao.selectList("rprt.workCharEvlRprt.searchWorkCharRprtList", params);
		 
		 return workCharRprtList;
	 }
	 
	 public int searchWorkCharRprtTotalCount(Map<String, Object> params) throws BizException
	 {
		 return dao.selectOne("rprt.workCharEvlRprt.searchWorkCharRprtTotalCount", params);
	 }

}
