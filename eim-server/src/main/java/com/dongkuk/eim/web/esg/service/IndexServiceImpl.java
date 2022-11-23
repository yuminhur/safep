package com.dongkuk.eim.web.esg.service;

import com.dongkuk.eim.exception.BizException;
import lombok.extern.log4j.Log4j2;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Log4j2
@Service
public class IndexServiceImpl implements IndexService {

    @Resource(name = "sqlSessionTemplate")
    private SqlSessionTemplate dao;

    @Override
    public List<Map<String, Object>> getIndexList(Map<String, Object> params) throws BizException {
        return dao.selectList("esg.index.getIndexList", params);
    }

    @Override
    public void saveIndexList(Map<String, Object> param) throws BizException {
        List<Map<String, Object>> list = (List<Map<String, Object>>) param.get("indexList");
        for (Map<String, Object> map : list) {
            switch (String.valueOf(map.get("crud"))) {
                case "C":
                    dao.insert("esg.index.insertIndex", map);
                    break;
                case "U":
                    dao.update("esg.index.updateIndex", map);
                    break;
            }
        }
    }

    @Override
    public List<Map<String, Object>> getIndexYears(Map<String, Object> params) throws BizException {
        return dao.selectList("esg.index.getIndexYears", params);
    }

    @Override
    public void saveIndexData(List<Map<String, Object>> list, List<String> years) throws BizException {
        for (Map<String, Object> map : list) {
            dao.update("esg.index.updateIndexForIndexData", map);

            String fileCrud = (String) map.get("fileCrud");

            Map<String, Object> p = new HashMap<>();
            p.put("fileSeq", map.get("fileSeq"));
            p.put("userId", map.get("userId"));

            if ("C".equals(fileCrud) || "U".equals(fileCrud)) {
                // 신규/수정 파일 사용 처리
                p.put("useYn", "Y");
                p.put("delYn", "N");
            } else if ("D".equals(fileCrud)) {
                // 기존 파일 삭제 처리
                p.put("useYn", "N");
                p.put("delYn", "Y");
            }
            dao.update("common.file.updateFile", p);

            for (String year : years) {
                Map<String, Object> yearMap = new HashMap<>();
                yearMap.put("indexSeq", map.get("indexSeq"));
                yearMap.put("year", year);
                yearMap.put("dataText", map.get("data_" + year));
                yearMap.put("userId", map.get("userId"));
                dao.update("esg.index.saveIndexYear", yearMap);
            }
        }
    }

    @Override
    public void saveApprovalData(List<String> years, List<Map<String, Object>> indexList) throws BizException {
        for (Map<String, Object> map : indexList) {
            map.put("indexSeq", null);
            map.put("approvalYn", "N");
            int indexSeq = dao.insert("esg.index.insertIndex", map);

            // 파일 처리
            String fileCrud = (String) map.get("fileCrud");

            Map<String, Object> p = new HashMap<>();
            p.put("fileSeq", map.get("fileSeq"));
            p.put("fileGroupKey", indexSeq);
            p.put("userId", map.get("userId"));

            if ("C".equals(fileCrud) || "U".equals(fileCrud)) {
                // 신규/수정 파일 사용 처리
                p.put("useYn", "Y");
                p.put("delYn", "N");
            } else if ("D".equals(fileCrud)) {
                // 기존 파일 삭제 처리
                p.put("useYn", "N");
                p.put("delYn", "Y");
            }
            dao.update("common.file.copyFile", p);

            // 연도별 데이터 insert
            for (String year : years) {
                Map<String, Object> yearMap = new HashMap<>();
                yearMap.put("indexSeq", indexSeq);
                yearMap.put("year", year);
                yearMap.put("dataText", map.get("data_" + year));
                yearMap.put("userId", map.get("userId"));
                dao.update("esg.index.saveIndexYear", yearMap);
            }
        }
    }

}
