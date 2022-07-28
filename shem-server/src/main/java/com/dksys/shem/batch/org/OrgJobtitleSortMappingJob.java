package com.dksys.shem.batch.org;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class OrgJobtitleSortMappingJob
{
	@Resource(name="insaSqlSessionTemplate")
    private SqlSessionTemplate insaDao;
	
	@Resource(name="batchSqlSessionTemplate")
    private SqlSessionTemplate shemDao;
	
	@Transactional
	public void process(String stndDt) throws Exception
	{
		log.info("{} process{}", this.getClass().getName(), stndDt);
		
		List<Map<String, String>> result = insaDao.selectList("insa.searchOrgJobtitleSortMapping");
		
		int delCnt = shemDao.delete("shem.main.deleteOrgJobtitleSortMapping");
		
		int insCnt = 0;
		for ( Map<String, String> data : result ) 
		{
			insCnt = insCnt + shemDao.insert("shem.main.insertOrgJobtitleSortMapping", data);
		}
		log.info("data count org/del/reg: {}/{}/{}", result.size(), delCnt, insCnt);
	}
}
