package com.dongkuk.eim.batch.org;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Component;

@Component
public class OrgJoblevelJob
{
	private final Logger log = LogManager.getLogger(this.getClass());
	
	@Resource(name="insaSqlSessionTemplate")
    private SqlSessionTemplate insaDao;
	
	@Resource(name="batchSqlSessionTemplate")
    private SqlSessionTemplate shemDao;
	
	public void process(String stndDt) throws Exception
	{
		log.info("process start [{}]", this.getClass().getName(), stndDt);
		
		List<Map<String, String>> result = insaDao.selectList("insa.searchOrgJoblevel");
		
		shemDao.delete("shem.main.deleteOrgJoblevel");
		
		int insCnt = 0;
		for ( Map<String, String> data : result ) 
		{
			shemDao.insert("shem.main.insertOrgJoblevel", data);
			insCnt = insCnt + 1;
		}
		
		log.info("prcess end search:{}, reg: {}", result.size(), insCnt);
	}
}
