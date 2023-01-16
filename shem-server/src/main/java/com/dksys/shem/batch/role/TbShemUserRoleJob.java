package com.dksys.shem.batch.role;

import lombok.extern.log4j.Log4j2;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Log4j2
@Component
public class TbShemUserRoleJob {

    @Resource(name = "batchSqlSessionTemplate")
    private SqlSessionTemplate shemDao;

    public void process(String stndDt) throws Exception {
        log.info("process start [{}]", this.getClass().getName(), stndDt);

        // SYS 제외하고 모두 삭제
        shemDao.insert("shem.main.deleteTbShemUserRole");

        // 운영관리자 등록(안전환경기획팀)
        shemDao.insert("shem.main.saveOperTbShemUserRole");

        // 사업장 운영관리자 등록(사업장의 안전환경팀)
        shemDao.insert("shem.main.saveSoperTbShemUserRole");

        // 일반 사용자 등록
        shemDao.insert("shem.main.saveUserTbShemUserRole");

        // 협력사 사용자 등록
        shemDao.insert("shem.main.savePtnTbShemUserRole");

        // VIP 등록
        shemDao.insert("shem.main.saveVipTbShemUserRole");

        log.info("prcess end");
    }

    public void updatePswd() throws Exception {
        shemDao.update("shem.main.updatePswd");
    }

}
