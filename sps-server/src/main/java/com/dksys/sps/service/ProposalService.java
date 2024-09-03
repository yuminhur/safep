package com.dksys.sps.service;

import com.dksys.sps.exception.BizException;
 import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletResponse;

public interface ProposalService {

    Map<String, String> getAppInfo();

    //void register(Map<String, Object> paramMap, MultipartFile[] images, MultipartFile[] actionImages) throws BizException;
    void register(Map<String, Object> paramMap, MultipartFile[] images, MultipartFile[] actionImages, MultipartFile[] attechFiles) throws BizException;
    
    //게시글 수정
    //void updater(Map<String, Object> paramMap, MultipartFile[] images, MultipartFile[] actionImages) throws BizException;
    void updater(Map<String, Object> paramMap, MultipartFile[] images, MultipartFile[] actionImages, MultipartFile[] newAttechFiles) throws BizException;

    //파일 다운로드
 	Map<String, Object> getFileInfo(Map<String, Object> paramMap) throws BizException;
    //댓글 등록
    void registerComment(Map<String, Object> paramMap, MultipartFile[] files, MultipartFile[] images) throws BizException;
    //댓글 수정
    void updateComment(Map<String, Object> paramMap, MultipartFile[] files, MultipartFile[] images) throws BizException;

    //대댓글 등록 
    void registerReply(Map<String, Object> paramMap, MultipartFile[] files, MultipartFile[] images) throws BizException;

    //대댓글 수정 
    void updateReply(Map<String, Object> paramMap, MultipartFile[] files, MultipartFile[] images) throws BizException;

    //좋아요 기능
    Map<String, Object> addLike(Map<String, Object> paramMap) throws BizException;
    
    //좋아요 삭제 기능
    Map<String, Object> deleteFeel(Map<String, Object> paramMap) throws BizException;
  
    //댓글 삭제 기능
    Map<String, Object> deleteReply(Map<String, Object> paramMap) throws BizException;

    Map<String, Object> getStepStatus(Map<String, Object> paramMap) throws BizException;

    List<Map<String, Object>> getList(Map<String, Object> paramMap) throws BizException;

    int getListTotalCount(Map<String, Object> paramMap) throws BizException;

    //신고내용 세부 정보
    Map<String, Object> getDetail(Map<String, Object> paramMap) throws BizException;
    
    //종아요 및 댓글 개수
    Map<String, Object> getDetailCnts(Map<String, Object> paramMap) throws BizException;
    
    //댓글 리스트 
    List<Map<String, Object>> getCommentList(Map<String, Object> paramMap) throws BizException;
    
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
    
    Map<String, Object> downloadAttechFile(Map<String, Object> paramMap) throws BizException;

}
