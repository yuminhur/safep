package com.dksys.shem.batch.org;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class OrgUnitJob
{
	private final Logger log = LogManager.getLogger(this.getClass());
	
	@Resource(name="insaSqlSessionTemplate")
    private SqlSessionTemplate insaDao;
	
	@Resource(name="batchSqlSessionTemplate")
    private SqlSessionTemplate shemDao;
	
	@Transactional
	public void process(String stndDt) throws Exception
	{
		log.info("process start [{}]", this.getClass().getName(), stndDt);
		
		List<Map<String, String>> result = insaDao.selectList("insa.searchOrgUnit");
		
		shemDao.delete("shem.main.deleteOrgUnit");
		
		int insCnt = 0;
		for ( Map<String, String> data : result ) 
		{
			if ( "DKS".equals(data.get("comOrgId")) ) {
				splitUpprOrgInfo(data);
			}
			
			shemDao.insert("shem.main.insertOrgUnit", data);
			insCnt = insCnt + 1;
		}
		log.info("prcess end search:{}, reg: {}", result.size(), insCnt);
	}
	
	private void splitUpprOrgInfo(Map<String, String> param)
	{
		String empType = "C";
        if ( param.get("unitFullId").indexOf("DKSM") > -1 ) {
            empType = "M";
        } 
		
		String str = param.get("unitFullName");
//		log.info("unitFullName: {}", param.get("unitFullName"));
		String strBlngOrg = str.replaceAll("동국제강그룹\\\\", "")
				               .replaceAll("동국제강\\\\", "")
				               .replaceAll("관리직\\\\", "")
				               .replaceAll("생산현장\\\\", "")
				               .replaceAll("사장\\\\", "")
				               .replaceAll("관리담당\\(생\\)\\\\", "")
				               .replaceAll("생산담당\\(생\\)\\\\", "")
				               .replaceAll("생산당담\\(생\\)\\\\", "");
		
//		log.info(strBlngOrg);
		List<String> orgBlngOrgList = new ArrayList<>();
		
		String [] arrOrg = strBlngOrg.split("\\\\");
		for ( String orgNm : arrOrg ) {
			orgBlngOrgList.add(orgNm);
		}

//		log.info(orgBlngOrgList.toString());
		
		if ( orgBlngOrgList.size() < 3 )
		{
			if ( "M".equals(empType) )
			{
	            if ( orgBlngOrgList.size() == 1 )
	            {
	            	if ( "비서팀".equals(orgBlngOrgList.get(0)) ) {
	            		orgBlngOrgList.add(0, "");
	            	}
	                else
	                {
	                	orgBlngOrgList.add("");
	                }
	            }
	            
	            orgBlngOrgList.add(0, "");
	            
	        } else {
	        	if ( orgBlngOrgList.size() == 1 ) {
	        		orgBlngOrgList.add("");
	        	}
	        	orgBlngOrgList.add("");
	        }
		}
		
		param.put("BLNG_ORG_NM_1", orgBlngOrgList.get(0));
		param.put("BLNG_ORG_NM_2", orgBlngOrgList.get(1));
		param.put("BLNG_ORG_NM_3", orgBlngOrgList.get(2));
	}
}
