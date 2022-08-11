package com.dksys.shem.web.rprt.service;

import javax.annotation.Resource;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;

@Service("jobStrsEvlRprtService")
public class JobStrsEvlRprtServiceImpl implements JobStrsEvlRprtService
{
   @Resource(name="sqlSessionTemplate")
   private SqlSessionTemplate dao;
   


}
