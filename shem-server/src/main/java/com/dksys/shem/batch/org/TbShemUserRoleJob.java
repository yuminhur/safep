package com.dksys.shem.batch.org;

import javax.annotation.Resource;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Component;

@Component
public class TbShemUserRoleJob
{
	private final Logger log = LogManager.getLogger(this.getClass());
	
	@Resource(name="batchSqlSessionTemplate")
    private SqlSessionTemplate shemDao;
	
	public void process(String stndDt) throws Exception
	{
		log.info("process start [{}]", this.getClass().getName(), stndDt);
		
		shemDao.insert("shem.main.saveTbShemUserRole");
		
		log.info("prcess end");
	}
	
	public void updatePswd() throws Exception
	{
		shemDao.update("shem.main.updatePswd");
	}
}
