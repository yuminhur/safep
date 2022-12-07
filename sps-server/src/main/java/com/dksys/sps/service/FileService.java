package com.dksys.sps.service;

import com.dksys.sps.exception.BizException;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

public interface FileService {

    List<Map<String, Object>> uploadImages(MultipartFile[] images) throws BizException;

}