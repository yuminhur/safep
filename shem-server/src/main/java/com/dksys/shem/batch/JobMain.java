package com.dksys.shem.batch;

import com.dksys.shem.batch.mail.MailJob;
import com.dksys.shem.batch.org.*;
import com.dksys.shem.batch.role.TbShemUserRoleJob;
import com.dksys.shem.util.XUtil;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.text.SimpleDateFormat;

@Log4j2
@Component
public class JobMain {

    @Autowired
    private OrgJobtitleSortMappingJob orgJobtitleSortMappingJob;        // 직책정렬매핑
    @Autowired
    private OrgJoblevelSortMappingJob orgJoblevelSortMappingJob;        // 직급정렬매핑
    @Autowired
    private OrgJobtitleJob orgJobtitleJob;                // 직책
    @Autowired
    private OrgJobpositionJob orgJobpsitionJob;                // 직위
    @Autowired
    private OrgAdditionaljobJob orgAdditionaljobJob;            // 겸직
    @Autowired
    private OrgUnitJob orgUnitJob;                    // 부서
    @Autowired
    private OrgPersonJob orgPersonJob;                    // 사원

    @Autowired
    private TbShemUserRoleJob tbShemUserRoleJob;                // 사원이 추가 된 경우는 UserGrp에 넣어주어야 함
    @Autowired
    private MailJob mailJob;                        // 메일

    private long startTime = 0l;

    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("YYYY-MM-DD HH:mm:ss.SSS");

    private String jobNm = "";
    private String stndDt = "";

    /**
     * (매일 새벽4시부터 시작)
     **/

    /**
     * 직책정렬매핑 테이블 동기화
     * 데이터 건수 2건
     * 처리시간   0초
     */
        @Scheduled(cron = "0 15 20 * * ?")
        //@Scheduled(cron = "0 0 4 * * ?")
        //@Scheduled(cron="0 0/1 * * * ?")
    public void saveOrgJobtitleSortMappingJob() throws Exception {
        startTime = System.currentTimeMillis();
        jobNm = "saveOrgJobtitleSortMappingJob";

        stndDt = XUtil.getCurrDate();
        orgJobtitleSortMappingJob.process(stndDt);

        processTime();
    }

    /**
     * 직급정렬매핑 테이블 동기화
     * 데이터 건수 3건
     * 처리시간   0초
     */
    //
 	     @Scheduled(cron = "0 16 20 * * ?")
 	    //@Scheduled(cron = "0 5 4 * * ?")
 	    //@Scheduled(cron="0 0/1 * * * ?")
    public void saveOrgJoblevelSortMappingJob() throws Exception {
        startTime = System.currentTimeMillis();
        jobNm = "saveOrgJoblevelSortMappingJob";

        stndDt = XUtil.getCurrDate();
        orgJoblevelSortMappingJob.process(stndDt);

        processTime();
    }

    /**
     * 직책 테이블 동기화
     * 데이터 건수 1316건
     * 처리시간   14초
     */
 	    @Scheduled(cron = "0 17 20 * * ?")
 	   //@Scheduled(cron = "0 10 4 * * ?")
 	   //@Scheduled(cron="0 0/1 * * * ?")
    public void saveOrgJobtitleJob() throws Exception {
        startTime = System.currentTimeMillis();
        jobNm = "saveOrgJobtitleJob";

        stndDt = XUtil.getCurrDate();
        orgJobtitleJob.process(stndDt);

        processTime();
    }

    /**
     * 직위 테이블 동기화
     * 데이터 건수 1196건
     * 처리시간   0초
     */
 	    @Scheduled(cron = "0 18 20 * * ?")
 	   //@Scheduled(cron = "0 15 4 * * ?")
 	   //@Scheduled(cron="0 0/1 * * * ?")
    public void saveOrgJobpsitionJob() throws Exception {
        startTime = System.currentTimeMillis();
        jobNm = "saveOrgJobpsitionJob";

        stndDt = XUtil.getCurrDate();
        orgJobpsitionJob.process(stndDt);

        processTime();
    }

    /**
     * 겸직 테이블 동기화
     * 데이터 건수 400건
     * 처리시간   3초
     */
//	@Scheduled(cron="0 20 4 * * ?")
//	@Scheduled(cron="0 0/1 * * * ?")
    public void saveOrgAdditionaljobJob() throws Exception {
        startTime = System.currentTimeMillis();
        jobNm = "saveOrgAdditionaljobJob";

        stndDt = XUtil.getCurrDate();
        orgAdditionaljobJob.process(stndDt);

        processTime();
    }

    /**
     * 부서 테이블 동기화
     * 데이터 건수 3757건
     * 처리시간   4초
     */
       @Scheduled(cron = "0 19 20 * * ?")
       //@Scheduled(cron = "0 25 4 * * ?")
       //@Scheduled(cron="0 0/1 * * * ?")
    public void saveOrgUnitJob() throws Exception {
        startTime = System.currentTimeMillis();
        jobNm = "saveOrgUnitJob";

        stndDt = XUtil.getCurrDate();
        orgUnitJob.process(stndDt);

        processTime();
    }

    /**
     * 사원 테이블 동기화
     * 데이터 건수 13007건
     * 처리시간   39초
     */
 	    @Scheduled(cron = "0 20 20 * * ?")
 	   //@Scheduled(cron = "0 35 4 * * ?")
 	   //@Scheduled(cron="0 0/1 * * * ?")
    public void saveOrgPersonJob() throws Exception {
        startTime = System.currentTimeMillis();
        jobNm = "saveOrgPersonJob";
        
        stndDt = XUtil.getCurrDate();
        orgPersonJob.process(stndDt);

        processTime();
    }

    /**
     * 사용자 권한 추가
     * 사원테이블 동기화 작업이 종료된 후에 실행이 되어야 함
     */
 	    @Scheduled(cron = "0 21 20 * * ?")
 	   //@Scheduled(cron = "0 50 4 * * ?")
 	   //@Scheduled(cron="0 0/1 * * * ?")
    public void saveTbShemUserRoleJob() throws Exception {
        startTime = System.currentTimeMillis();
        jobNm = "saveTbShemUserRoleJob";

        stndDt = XUtil.getCurrDate();
        tbShemUserRoleJob.process(stndDt);

        processTime();
    }

    /**
     * 메일 전송 배치
     * 2분에 50건식 전송
     * 3초에 1건씩 발송 -> 1분 20건 -> 2분 40건 -> 3분 ->60건
     * 5분 -> 50건
     */
    @Scheduled(cron = "0 0/5 * * * ?")
    public void sendMailJob() throws Exception {
        final String SYS_DIV = System.getProperty("spring.profiles.active");

        stndDt = XUtil.getCurrDate();

        log.info("sendMailJob SYSTEM/STND_DT:{}/{}", SYS_DIV, stndDt);
        if (!XUtil.isEmpty(SYS_DIV) && ("dev".equals(SYS_DIV) || "prd".equals(SYS_DIV))) {
            startTime = System.currentTimeMillis();
            jobNm = "sendMailJob";

            mailJob.process(stndDt);

            processTime();
        }
    }

    /**
     * 비밀번호 초기화 1234로 변경
     */
   // @Scheduled(cron = "0 55 4 * * ?")
 	//@Scheduled(cron="0 0/1 * * * ?")
    public void updatePswd() throws Exception {
        final String SYS_DIV = System.getProperty("spring.profiles.active");

        stndDt = XUtil.getCurrDate();

        log.info("updatePswd SYSTEM/STND_DT:{}/{}", SYS_DIV, stndDt);
//		if ( "dev".equals(SYS_DIV) || ( "prd".equals(SYS_DIV) && Integer.parseInt(stndDt) < 20221012 ) )
        if ("dev".equals(SYS_DIV)) {
            startTime = System.currentTimeMillis();
            jobNm = "updatePswd";

            tbShemUserRoleJob.updatePswd();

            processTime();
        }
    }


    private void processTime() {
        long endTime = System.currentTimeMillis();
        long procTime = (endTime - startTime) / 1000;
        log.info("[{}][{}] 시작시각:{}, 종료시각:{}, 처리시간 : {}(ms)", stndDt, jobNm, simpleDateFormat.format(startTime), simpleDateFormat.format(endTime), procTime);
    }
}
