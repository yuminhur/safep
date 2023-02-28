package com.dksys.sps.service;

import com.dksys.sps.exception.BizException;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

public interface ProposalService {

    Map<String, String> getAppInfo();

    void register(Map<String, Object> paramMap, MultipartFile[] images, MultipartFile[] actionImages) throws BizException;

    Map<String, Object> getStepStatus(Map<String, Object> paramMap) throws BizException;

    List<Map<String, Object>> getList(Map<String, Object> paramMap) throws BizException;

    int getListTotalCount(Map<String, Object> paramMap) throws BizException;

    Map<String, Object> getDetail(Map<String, Object> paramMap) throws BizException;

    List<Map<String, Object>> getImages(Map<String, Object> paramMap) throws BizException;

    void withdraw(Map<String, Object> paramMap) throws BizException;

    void refuse(Map<String, Object> paramMap) throws BizException;

    void updateActionOrg(Map<String, Object> paramMap) throws BizException;

    void updateReassignActionOrg(Map<String, Object> paramMap) throws BizException;

    void updateActionUser(Map<String, Object> paramMap) throws BizException;

    void updateActionDetail(Map<String, Object> paramMap, MultipartFile[] images) throws BizException;

    void updateActionOrgApproved(Map<String, Object> paramMap) throws BizException;

    void updateToComplete(Map<String, Object> paramMap) throws BizException;

    void deleteProposal(Map<String, Object> paramMap) throws BizException;

    Map<String, Object> getWorkAreaStepStatus(Map<String, Object> paramMap) throws BizException;

    List<Map<String, Object>> getOrgStepStatusByPlace1Cd(Map<String, Object> paramMap) throws BizException;

}
