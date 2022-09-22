package com.dksys.shem.batch.role;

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
		
		shemDao.insert("shem.main.deleteTbShemUserRole");
		
		shemDao.insert("shem.main.saveOperTbShemUserRole");
		
		shemDao.insert("shem.main.saveSoperTbShemUserRole");
		
		shemDao.insert("shem.main.saveUserTbShemUserRole");
		
		log.info("prcess end");
	}
	
	public void updatePswd() throws Exception
	{
		shemDao.update("shem.main.updatePswd");
	}
}
