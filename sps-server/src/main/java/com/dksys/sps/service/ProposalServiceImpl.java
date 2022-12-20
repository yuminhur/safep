package com.dksys.sps.service;

import com.dksys.sps.exception.BizException;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Log4j2
@RequiredArgsConstructor
@Service
public class ProposalServiceImpl implements ProposalService {

    @Resource(name = "sqlSessionTemplate")
    private SqlSessionTemplate dao;

    private final FileService fileService;

    // 신고 등록
    @Override
    public void register(Map<String, Object> paramMap, MultipartFile[] images) throws BizException {
        String place1Cd = (String) paramMap.get("place1Cd");
        String orgId = (String) paramMap.get("orgId");

        String safetyTeamOrgId = null;
        String safetyTeamOrgNm = null;

        switch (place1Cd) {
            case "0001":
                safetyTeamOrgId = "DKS50143379";
                safetyTeamOrgNm = "안전환경기획팀";
                break;
            case "1200":
                safetyTeamOrgId = "DKS10005050";
                safetyTeamOrgNm = "안전환경팀(포항)";
                break;
            case "1300":
                safetyTeamOrgId = "DKS10005113";
                safetyTeamOrgNm = "안전환경팀(인천)";
                break;
            case "1400":
                safetyTeamOrgId = "DKS10005135";
                safetyTeamOrgNm = "신평형강생산팀";
                break;
            case "1500":
                safetyTeamOrgId = "DKS50095884";
                safetyTeamOrgNm = "안전환경팀(당진)";
                break;
            case "1600":
                safetyTeamOrgId = "DKS50106510";
                safetyTeamOrgNm = "안전환경팀(부산)";
                break;
            case "1800":
                safetyTeamOrgId = "DKS50149869";
                safetyTeamOrgNm = "빌딩솔루션생산팀";
                break;
        }
        paramMap.put("safetyTeamOrgId", safetyTeamOrgId);
        paramMap.put("safetyTeamOrgNm", safetyTeamOrgNm);

        dao.insert("proposal.register", paramMap);
        long seq = Long.valueOf(paramMap.get("newSeq").toString());

        log.debug("#### seq: {}", seq);

        if (images != null && images.length > 0) {
            List<Map<String, Object>> imageList = this.fileService.uploadImages(images);
            for (Map<String, Object> map : imageList) {
                map.put("proposalSeq", seq);
                map.put("typeCd", "10");
                map.put("userId", paramMap.get("userId"));

                dao.insert("proposal.registerImage", map);
            }
        }
    }

    // 신고 현황 > 진행스텝 현황 조회
    @Override
    public Map<String, Object> getStepStatus(Map<String, Object> paramMap) throws BizException {
        return dao.selectOne("proposal.getStepStatus", paramMap);
    }

    // 신고 현황 > 목록 조회
    @Override
    public List<Map<String, Object>> getList(Map<String, Object> paramMap) throws BizException {
        return dao.selectList("proposal.getList", paramMap);
    }

    // 신고 현황 > 목록 조회(COUNT)
    @Override
    public int getListTotalCount(Map<String, Object> paramMap) throws BizException {
        return dao.selectOne("proposal.getListTotalCount", paramMap);
    }

    // 신고 현황 > 상세 팝업 > 상세 정보 조회
    @Override
    public Map<String, Object> getDetail(Map<String, Object> paramMap) throws BizException {
        Map<String, Object> detail = dao.selectOne("proposal.getDetail", paramMap);
        detail.put("images", this.dao.selectList("proposal.getImages", paramMap));
        return detail;
    }

    // 신고 현황 > 상세 팝업 > 신고 건별 이미지 조회
    @Override
    public List<Map<String, Object>> getImages(Map<String, Object> paramMap) throws BizException {
        return dao.selectList("proposal.getImages", paramMap);
    }

    // 신고 현황 > 상세 팝업 > 신고 철회
    @Override
    public void withdraw(Map<String, Object> paramMap) throws BizException {
        dao.update("proposal.withdraw", paramMap);
        this.insertProposalStatusHistory(Long.valueOf(paramMap.get("proposalSeq").toString()), (String) paramMap.get("statusCd"), "0900");
    }

    // 신고 현황 > 상세 팝업 > 미승인
    @Override
    public void refuse(Map<String, Object> paramMap) throws BizException {
        dao.update("proposal.refuse", paramMap);
        this.insertProposalStatusHistory(Long.valueOf(paramMap.get("proposalSeq").toString()), (String) paramMap.get("statusCd"), "0910");
    }

    // 신고 현황 > 상세 팝업 > 조치부서 배정
    @Override
    public void updateActionOrg(Map<String, Object> paramMap) throws BizException {
        dao.update("proposal.updateActionOrg", paramMap);
        this.insertProposalStatusHistory(Long.valueOf(paramMap.get("proposalSeq").toString()), "0200", "0300");
    }

    // 신고 현황 > 상세 팝업 > 조치자 배정
    @Override
    public void updateActionUser(Map<String, Object> paramMap) throws BizException {
        dao.update("proposal.updateActionUser", paramMap);
        dao.insert("proposal.insertActionUserHistory", paramMap);
        this.insertProposalStatusHistory(Long.valueOf(paramMap.get("proposalSeq").toString()), "0300", "0400");
    }

    // 조치내용 등록
    @Override
    public void updateActionDetail(Map<String, Object> paramMap, MultipartFile[] images) throws BizException {
        dao.update("proposal.updateActionDetail", paramMap);

        if (images != null && images.length > 0) {
            Map<String, Object> deleteParam = new HashMap<>();
            deleteParam.put("proposalSeq", paramMap.get("proposalSeq"));
            deleteParam.put("typeCd", "20");
            dao.insert("proposal.deleteImage", deleteParam);

            List<Map<String, Object>> imageList = this.fileService.uploadImages(images);
            for (Map<String, Object> map : imageList) {
                map.put("proposalSeq", paramMap.get("proposalSeq"));
                map.put("typeCd", "20");
                map.put("userId", paramMap.get("userId"));

                dao.insert("proposal.registerImage", map);
            }
        }

        this.insertProposalStatusHistory(Long.valueOf(paramMap.get("proposalSeq").toString()), "0400", "0500");
    }

    // 조치부서 팀장 승인
    @Override
    public void updateActionOrgApproved(Map<String, Object> paramMap) throws BizException {
        dao.update("proposal.updateActionOrgApproved", paramMap);
        this.insertProposalStatusHistory(Long.valueOf(paramMap.get("proposalSeq").toString()), "0500", "0600");
    }

    // 안전환경팀 승인
    @Override
    public void updateCompleted(Map<String, Object> paramMap) throws BizException {
        Long proposalSeq = Long.valueOf(paramMap.get("proposalSeq").toString());

        dao.update("proposal.updateCompleted", paramMap);
        this.insertProposalStatusHistory(proposalSeq, "0600", "0700");

        /*
        Map<String, Object> detail = dao.selectOne("proposal.getDetail", paramMap);

        // 이메일 발송
        RestTemplate restTemplate = new RestTemplate();

        Map<String, Object> param = new HashMap<>();
        param.put("sysDivCd", "SPS");
        param.put("userId", (String) detail.get("userId"));
        param.put("email", (String) detail.get("email"));

        String url = "http://localhost:8400/api/v1/sendEmail.sm";
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(param, headers);
        ResponseEntity<String> res = restTemplate.postForEntity(url, entity, String.class);
        */
    }

    private void insertProposalStatusHistory(long proposalSeq, String beforeStatusCd, String afterStatusCd) throws BizException {
        Map<String, Object> paramMap = new HashMap<>();
        paramMap.put("proposalSeq", proposalSeq);
        paramMap.put("beforeStatusCd", beforeStatusCd);
        paramMap.put("afterStatusCd", afterStatusCd);
        dao.insert("proposal.insertProposalStatusHistory", paramMap);
    }

}
