package com.dksys.shem.batch;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.dksys.shem.batch.org.OrgInfoJob;
import com.dksys.shem.util.XUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class JobMain
{
	@Autowired
	private OrgInfoJob orgInfoJob;
	
	// 부서/직급/직책/직위/사원 테이블 동기화 (매일 새벽4시)
	@Scheduled(cron="0 0 4 * * ?")
    public void doSaveOrgInfoJob() throws Exception
    {
		String stndDt = XUtil.getCurrDate();
		
		orgInfoJob.process(stndDt);
    }
}
