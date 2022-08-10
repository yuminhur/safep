package com.dksys.shem.batch.org;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class OrgJoblevelSortMappingJob
{
	private final Logger log = LogManager.getLogger(this.getClass());
	
	@Resource(name="insaSqlSessionTemplate")
    private SqlSessionTemplate insaDao;
	
	@Resource(name="batchSqlSessionTemplate")
    private SqlSessionTemplate shemDao;
	
	@Transactional
	public void process(String stndDt) throws Exception
	{
		log.info("{} process{}", this.getClass().getName(), stndDt);
		
		List<Map<String, String>> result = insaDao.selectList("insa.searchOrgJoblevelSortMapping");
		
		int delCnt = shemDao.delete("shem.main.deleteOrgJoblevelSortMapping");
		
		int insCnt = 0;
		for ( Map<String, String> data : result ) 
		{
			insCnt = insCnt + shemDao.insert("shem.main.insertOrgJoblevelSortMapping", data);
		}
		log.info("data count org/del/reg: {}/{}/{}", result.size(), delCnt, insCnt);
	}
}
