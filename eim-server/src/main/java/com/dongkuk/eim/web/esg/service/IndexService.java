package com.dongkuk.eim.web.esg.service;

import com.dongkuk.eim.exception.BizException;

import java.util.List;
import java.util.Map;

public interface IndexService {

    List<Map<String, Object>> getIndexList(Map<String, Object> param) throws BizException;
    
    //List<Map<String, Object>> getIndexMonthList(Map<String, Object> param) throws BizException;

    List<Map<String, Object>> getDataSheetIndexYears(Map<String, Object> param) throws BizException;   
 
    List<Map<String, Object>> getTotalList(Map<String, Object> param) throws BizException;

    void saveIndexList(Map<String, Object> param) throws BizException;

    List<Map<String, Object>> getIndexYears(Map<String, Object> params) throws BizException;
    
    //월별인덱스 데이터 
    List<Map<String, Object>> getIndexMonths(Map<String, Object> params) throws BizException;

    void saveIndexData(List<Map<String, Object>> list, List<String> years) throws BizException;

    //파일 업로드 인덱스 목록 저장
    Map<String, Object> saveUploadIndexData(List<Map<String, Object>> list, String year, String registerFormSeq, int fileSeq, String userId) throws BizException;
    
    String getManagerIdByUserId(Map<String, Object> params) throws BizException;

    void saveApprovalData(List<String> years, List<Map<String, Object>> approvalList) throws BizException;

    void completeApprovalData(Map<String, Object> param) throws BizException;

    List<Map<String, Object>> getSapinfoData(Map<String, Object> param) throws BizException;

    //sap 데이터 저장(인사)
    void saveSapDataList(List<Map<String, Object>> param) throws BizException;
    
    //인덱스별 데이터 관리 > 월별 저장
    void saveIndexMonthData(List<Map<String, Object>> list) throws BizException;
    
    // 인덱스별 데이터 관리 > 월별 데이터 가져오기
    List<Map<String, Object>> getMonthDataList(Map<String, Object> param) throws BizException;
    
    // 인덱스별 데이터 관리 > 수식가능한 데이터 리스트
    List<Map<String, Object>> getCalculationDataList(Map<String, Object> param) throws BizException;
    
    List<Map<String, Object>> calculateAddData(String year,Integer keyIssueSeq, List<Map<String, Object>> calculateList) throws BizException;
    
    List<Map<String, Object>> calculateDivideData(String year,Integer keyIssueSeq, List<Map<String, Object>> calculateList) throws BizException;
    
    List<Map<String, Object>> saveCalculateData(String year,String userId, List<Map<String, Object>> calculateList) throws BizException;
    
    
    // 인덱스별 데이터 관리 > 수식가능한 데이터 리스트
    List<Map<String, Object>> getSingleDataList(Map<String, Object> param) throws BizException;
 
    List<Map<String, Object>> getFormSheetIndexYear(Map<String, Object> param) throws BizException;  
  
    List<Map<String, Object>> getFormIndexMonths(Map<String, Object> params) throws BizException;

    // 데이터열람 권한관리 저장
    void saveViewIndexList(Map<String, Object> param) throws BizException;
 
    //원본 데이터
    List<Map<String, Object>> getOriginalDataList(Map<String, Object> params) throws BizException;

    //파일 업로드한 데이터
    List<Map<String, Object>> getUploadDataList(Map<String, Object> params) throws BizException;
    
    //원본과 새파일 업로드한 데이터
    List<Map<String, Object>> getUploadDataListALL(Map<String, Object> params) throws BizException;

    
    List<Map<String, Object>> getCalculationSingleDataList(Map<String, Object> param) throws BizException;
    
    
}