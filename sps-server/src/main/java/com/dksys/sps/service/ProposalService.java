package com.dksys.sps.service;

import com.dksys.sps.exception.BizException;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

public interface ProposalService {

    void register(Map<String, Object> paramMap, MultipartFile[] images) throws BizException;

}
