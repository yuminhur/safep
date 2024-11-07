package com.dongkuk.eim.web.stnd.service;

import com.dongkuk.eim.exception.BizException;

import java.util.List;
import java.util.Map;

public interface UserRoleMngService {
    //사용자기본목록 조회
    List<Map<String, Object>> searchUserBaseList(Map<String, Object> params) throws BizException;

    //사용자기본목록 cnt 조회
    int searchUserBaseTotalCount(Map<String, Object> params) throws BizException;

    //사용자역할목록 조회
    List<Map<String, Object>> searchUserRoleList(Map<String, Object> params) throws BizException;

    //사용자역할목록 cnt 조회
    int searchUserRoleTotalCount(Map<String, Object> params) throws BizException;

    //역할코드목록 조회
    List<Map<String, Object>> searchRoleCdList(Map<String, Object> params) throws BizException;

    //사용자역할 저장
    void saveUserRoleList(Map<String, Object> params) throws BizException;

    // 관리자 여부 판별
    boolean getIsAdmin(String encUserId) throws BizException;
    
    
    String getIsComOrgId(String encUserId) throws BizException;
    
    //사용자/부서 소지 권한 조회
    List<Map<String, Object>> getAuthList(Map<String, Object> params) throws BizException;
    

}
