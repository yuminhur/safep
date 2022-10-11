package com.dongkuk.eim.batch.org;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Component
public class OrgInfoJob
{
	private final Logger log = LogManager.getLogger(this.getClass());
	
	@Resource(name="insaSqlSessionTemplate")
    private SqlSessionTemplate insaDao;
	
	@Resource(name="batchSqlSessionTemplate")
    private SqlSessionTemplate shemDao;
	
	public void process(String stndDt) throws Exception
	{
		log.info("sync org data : {}", stndDt);
		
		// 직급테이블 동기화
//		this.syncJobLevel(stndDt);
		
		// 직위테이블 동기화
//		this.syncJobPosition(stndDt);
		
		// 직책테이블 동기화
//		this.syncJobTitle(stndDt);
		
		// 부서테이블 동기화
//		this.syncOrgUnit(stndDt);
		
		// 사원테이블 동기화
//		this.syncOrgPerson(stndDt);
		
		// 겸직테이블 동기화
//		this.syncAdditionJob(stndDt);
		
		// 직급정렬매핑테이블 동기화
//		this.syncOrgJobLevelSortMapping(stndDt);
		
		// 직책정렬매핑테이블 동기화
		this.syncOrgJobTitleSortMapping(stndDt);
	}
	
	// 직급테이블 동기화
	private void syncJobLevel(String stndDt)
	{
		log.info("syncJobLevel");
		
		List<Map<String, String>> result = insaDao.selectList("insa.searchJobLevl");
		
		int cnt = shemDao.insert("shem.main.insertJobLevel", result);
		log.info("data count org/reg: {}/{}", result.size(), cnt);
	}
	
	// 직위테이블 동기화
	private void syncJobPosition(String stndDt)
	{
		log.info("syncJobPosition");
		
		List<Map<String, String>> result = insaDao.selectList("insa.searchJobPosition");
		
		int cnt = shemDao.insert("shem.main.insertJobPosition", result);
		log.info("data count org/reg: {}/{}", result.size(), cnt);
	}
	
	// 직책테이블 동기화
	private void syncJobTitle(String stndDt)
	{
		log.info("syncJobTitle");
		
		List<Map<String, String>> result = insaDao.selectList("insa.searchJobTitle");
		
		int cnt = shemDao.insert("shem.main.insertJobTitle", result);
		log.info("data count org/reg: {}/{}", result.size(), cnt);
	}
	
	// 부서테이블 동기화
	private void syncOrgUnit(String stndDt)
	{
		log.info("syncOrgUnit");
		
		List<Map<String, String>> result = insaDao.selectList("insa.searchOrgUnit");
		
		int cnt = shemDao.insert("shem.main.insertOrgUnit", result);
		log.info("data count org/reg: {}/{}", result.size(), cnt);
	}
	
	// 사원테이블 동기화
	private void syncOrgPerson(String stndDt)
	{
		log.info("syncOrgPerson");
		
		List<Map<String, String>> result = insaDao.selectList("insa.searchOrgPerson");
		
		int cnt = shemDao.insert("shem.main.insertOrgPerson", result);
		shemDao.flushStatements();
		
		log.info("data count org/reg: {}/{}", result.size(), cnt);
	}
	
	// 겸직테이블 동기화
	private void syncAdditionJob(String stndDt)
	{
		log.info("syncAdditionJob");
		
		List<Map<String, String>> result = insaDao.selectList("insa.searchAdditionJob");
		
		int cnt = shemDao.insert("shem.main.insertAdditionJob", result);
		log.info("data count org/reg: {}/{}", result.size(), cnt);
	}
	
	// 직급정렬매핑테이블 동기화
	private void syncOrgJobLevelSortMapping(String stndDt)
	{
		log.info("syncOrgJobLevelSortMapping");
		
		List<Map<String, String>> result = insaDao.selectList("insa.searchOrgJobLevelSortMapping");
		
		int delCnt = shemDao.delete("shem.main.deleteOrgJobLevelSortMapping");
		
		int insCnt = 0;
		for ( Map<String, String> data : result ) 
		{
			insCnt = insCnt + shemDao.insert("shem.main.insertOrgJobLevelSortMapping", result);
		}
		log.info("data count org/del/reg: {}/{}/{}", result.size(), delCnt, insCnt);
	}
	
	// 직책정렬매핑테이블 동기화
	private void syncOrgJobTitleSortMapping(String stndDt)
	{
		log.info("syncOrgJobTitleSortMapping");
		
		List<Map<String, String>> result = insaDao.selectList("insa.searchOrgJobTitleSortMapping");
		
		int delCnt = shemDao.delete("shem.main.deleteOrgJobTitleSortMapping");
		
		int insCnt = 0;
		for ( Map<String, String> data : result ) 
		{
			insCnt = insCnt + shemDao.insert("shem.main.insertOrgJobTitleSortMapping", data);
		}
		log.info("data count org/del/reg: {}/{}/{}", result.size(), delCnt, insCnt);
	}
}
