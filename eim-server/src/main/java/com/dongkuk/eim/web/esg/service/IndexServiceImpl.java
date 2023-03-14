package com.dongkuk.eim.web.esg.service;

import com.dongkuk.eim.api.service.RFCService;
import com.dongkuk.eim.exception.BizException;
import lombok.extern.log4j.Log4j2;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Log4j2
@Service
public class IndexServiceImpl implements IndexService {

    @Autowired
    private RFCService rfcService;

    @Resource(name = "sqlSessionTemplate")
    private SqlSessionTemplate dao;

    @Resource(name = "userSqlSessionTemplate")
    private SqlSessionTemplate userDao;

    @Override
    public List<Map<String, Object>> getIndexList(Map<String, Object> params) throws BizException {
        return dao.selectList("esg.index.getIndexList", params);
    }

    @Override
    public void saveSapDataList(List<Map<String, Object>> param) throws BizException {
        for (int i = 0; i < param.size(); i++) {
            this.insertSapDataList(param.get(i));
        }
    }

    public void insertSapDataList(Map<String, Object> param) throws BizException {


        int cnt = 0;
        int result = 0;

        //해당 년도 체크
        cnt = dao.selectOne("esg.index.getIndexyearCnt", param);


        if (cnt == 0) {
            result = dao.insert("esg.index.insertSapDataList", param);
        } else {
            result = dao.update("esg.index.updateSapDataList", param);
        }

        if (result == 0) {
            throw new BizException("ECOM999", new String[]{"sap저장을 실패하였습니다."});
        }
    }

    @Override
    public void saveIndexList(Map<String, Object> param) throws BizException {
        List<Map<String, Object>> list = (List<Map<String, Object>>) param.get("indexList");
        for (Map<String, Object> map : list) {
            map.put("USE_YN", "Y");
            switch (String.valueOf(map.get("crud"))) {
                case "C":
                    this.dao.insert("esg.index.insertIndex", map);
                    break;
                case "U":
                    this.dao.update("esg.index.updateIndex", map);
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

            if (map.get("fileSeq") != null) {
                String fileCrud = (String) map.get("fileCrud");
                if (!"R".equals(fileCrud)) {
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
                    this.dao.update("common.file.updateFile", p);
                }
            }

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
    public String getManagerIdByUserId(Map<String, Object> params) throws BizException {
        return this.userDao.selectOne("user.getManagerIdByUserId", params);
    }

    @Override
    public void saveApprovalData(List<String> years, List<Map<String, Object>> approvalList) throws BizException {
        for (Map<String, Object> map : approvalList) {
            // 인덱스 데이터 생성
            map.put("approvalYn", "N");
            map.put("useYn", "N");
            this.dao.insert("esg.index.insertIndex", map);
            int newIndexSeq = (int) map.get("newIndexSeq");

            // 연도별 데이터 복사(사용하지 않는 년도 데이터도 복사하기 위함)
            this.dao.insert("esg.index.copyIndexYear", map);

            // 파일 복사
            if (map.get("fileSeq") != null) {
                String fileCrud = (String) map.get("fileCrud");
                if ("C".equals(fileCrud) || "R".equals(fileCrud) || "U".equals(fileCrud)) {
                    Map<String, Object> p = new HashMap<>();
                    p.put("fileSeq", map.get("fileSeq"));
                    p.put("fileGroupKey", newIndexSeq);
                    p.put("userId", map.get("userId"));
                    p.put("useYn", "Y");
                    p.put("delYn", "N");
                    this.dao.insert("common.file.copyFile", p);
                }
            }

            // 연도별 데이터 merge
            for (String year : years) {
                Map<String, Object> yearMap = new HashMap<>();
                yearMap.put("indexSeq", newIndexSeq);
                yearMap.put("year", year);
                yearMap.put("dataText", map.get("data_" + year));
                yearMap.put("userId", map.get("userId"));
                this.dao.update("esg.index.saveIndexYear", yearMap);
            }
        }
    }

    @Override
    public void completeApprovalData(Map<String, Object> param) throws BizException {
        // 기존 인덱스 비사용 처리
        this.dao.update("esg.index.updateIndexsUseYn", param);
        // 새 인덱스 승인 처리
        this.dao.update("esg.index.updateIndexsApprovalYn", param);
    }

    @Override
    public List<Map<String, Object>> getSapinfoData(String years) throws BizException {
        //인사 정보 리스트
        List<Map<String, Object>> resultTable = null;
        resultTable = rfcService.getSapinfoData(years);
        return resultTable;
    }

}
