package com.dksys.shem.batch.org;

import javax.annotation.Resource;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class TbShemUserRoleJob
{
	@Resource(name="batchSqlSessionTemplate")
    private SqlSessionTemplate shemDao;
	
	@Transactional
	public void process(String stndDt) throws Exception
	{
		log.info("{} process{}", this.getClass().getName(), stndDt);
		
		int insCnt = shemDao.insert("shem.main.saveTbShemUserRole");
		
		log.info("data count reg: {}", insCnt);
	}
}
