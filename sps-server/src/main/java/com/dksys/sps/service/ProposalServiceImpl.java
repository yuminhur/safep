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
    public void register(Map<String, Object> paramMap, MultipartFile[] images) throws BizException {
        dao.insert("proposal.register", paramMap);
        long seq = Long.valueOf(paramMap.get("newSeq").toString());

        log.debug("#### seq: {}", seq);

        List<Map<String, Object>> imageList = this.fileService.uploadImages(images);

        for (Map<String, Object> map : imageList) {
            map.put("proposalSeq", seq);
            map.put("typeCd", "10");
            map.put("createDt", paramMap.get("createDt"));
            map.put("userId", paramMap.get("userId"));

            dao.insert("proposal.registerImage", map);
        }
    }

}
