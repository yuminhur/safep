package com.dksys.sps.service;

import com.dksys.sps.exception.BizException;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

@Log4j2
@RequiredArgsConstructor
@Service
public class ProposalServiceImpl implements ProposalService {

    @Resource(name = "sqlSessionTemplate")
    private SqlSessionTemplate dao;

    private final FileService fileService;

    // 등록
    @Override
    public void register(Map<String, Object> paramMap, MultipartFile[] images) throws BizException {
        dao.insert("proposal.register", paramMap);
        long seq = Long.valueOf(paramMap.get("newSeq").toString());

        log.debug("#### seq: {}", seq);

        if (images != null && images.length > 0) {
            List<Map<String, Object>> imageList = this.fileService.uploadImages(images);
            for (Map<String, Object> map : imageList) {
                map.put("proposalSeq", seq);
                map.put("typeCd", "10");
                map.put("createId", paramMap.get("createId"));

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
        Map<String, Object> detail =  dao.selectOne("proposal.getDetail", paramMap);
        detail.put("images", this.dao.selectList("proposal.getImages", paramMap));
        return detail;
    }

    // 신고 현황 > 상세 팝업 > 신고 건별 이미지 조회
    @Override
    public List<Map<String, Object>> getImages(Map<String, Object> paramMap) throws BizException {
        return dao.selectList("proposal.getImages", paramMap);
    }

    // 신고 현황 > 상세 팝업 > 조치부서 배정
    @Override
    public void updateActionOrg(Map<String, Object> paramMap) throws BizException {
        // TODO: 히스토리 dao.insert
        dao.update("proposal.updateActionOrg", paramMap);
    }

    // 신고 현황 > 상세 팝업 > 조치자 배정
    @Override
    public void updateActionUser(Map<String, Object> paramMap) throws BizException {
        // TODO: 히스토리 dao.insert
        dao.update("proposal.updateActionUser", paramMap);
    }

    // 조치내용 등록
    @Override
    public void updateActionDetail(Map<String, Object> paramMap, MultipartFile[] images) throws BizException {
        dao.update("proposal.updateActionDetail", paramMap);

        if (images != null && images.length > 0) {
            List<Map<String, Object>> imageList = this.fileService.uploadImages(images);
            for (Map<String, Object> map : imageList) {
                map.put("proposalSeq", paramMap.get("proposalSeq"));
                map.put("typeCd", "20");
                map.put("createId", paramMap.get("userId"));

                dao.insert("proposal.registerImage", map);
            }
        }
    }

    // 조치내용 등록
    @Override
    public void updateActionOrgApproved(Map<String, Object> paramMap) throws BizException {
        dao.update("proposal.updateActionOrgApproved", paramMap);
    }

    // 조치내용 등록
    @Override
    public void updateCompleted(Map<String, Object> paramMap) throws BizException {
        dao.update("proposal.updateCompleted", paramMap);
    }

}
