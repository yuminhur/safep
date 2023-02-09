package com.dksys.shem.batch.org;

import lombok.extern.log4j.Log4j2;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

@Log4j2
@Component
public class OrgJobtitleSortMappingJob {

    @Resource(name = "insaSqlSessionTemplate")
    private SqlSessionTemplate insaDao;

    @Resource(name = "batchSqlSessionTemplate")
    private SqlSessionTemplate shemDao;

    @Transactional
    public void process(String stndDt) throws Exception {
        log.info("process start [{}, {}]", this.getClass().getName(), stndDt);

        List<Map<String, String>> result = insaDao.selectList("insa.searchOrgJobtitleSortMapping");

        shemDao.delete("shem.main.deleteOrgJobtitleSortMapping");

        int insCnt = 0;
        for (Map<String, String> data : result) {
            shemDao.insert("shem.main.insertOrgJobtitleSortMapping", data);
            insCnt = insCnt + 1;
        }

        log.info("prcess end search:{}, reg: {}", result.size(), insCnt);
    }

}

