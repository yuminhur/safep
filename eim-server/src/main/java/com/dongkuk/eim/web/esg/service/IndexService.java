package com.dongkuk.eim.web.esg.service;

import com.dongkuk.eim.exception.BizException;

import java.util.List;
import java.util.Map;

public interface IndexService {

    List<Map<String, Object>> getIndexList(Map<String, Object> param) throws BizException;

    void saveIndexList(Map<String, Object> param) throws BizException;

    List<Map<String, Object>> getIndexYears(Map<String, Object> params) throws BizException;

    void saveIndexData(List<Map<String, Object>> list, List<String> years) throws BizException;

    String getManagerIdByUserId(Map<String, Object> params) throws BizException;

    void saveApprovalData(List<String> years, List<Map<String, Object>> approvalList) throws BizException;

    void completeApprovalData(Map<String, Object> param) throws BizException;

    List<Map<String, Object>> getSapinfoData(String years) throws BizException;

    //sap 데이터 저장(인사)
    void saveSapDataList(List<Map<String, Object>> param) throws BizException;

}