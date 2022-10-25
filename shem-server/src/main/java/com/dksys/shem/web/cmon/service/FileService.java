package com.dksys.shem.web.cmon.service;

import java.util.List;
import java.util.Map;

import org.springframework.web.multipart.MultipartFile;

import com.dksys.shem.exception.BizException;

public interface FileService
{
   public static final String SYS_DIV_SES  = "SES";
   public static final String SYS_DIV_SPS  = "SPS";
   public static final String SUB_DIV_PRPS = "PRPS";
   
   
   void uploadFile(MultipartFile file, Map<String, Object> params)  throws BizException;
   
   void uploadFile(MultipartFile[] files, Map<String, Object> params) throws BizException;
   
   List<String> uploadFile( MultipartFile[] files, String sysDivCd, String subDiv) throws BizException;
   
   void deleteFile(String fileNo)  throws BizException;
   
   void deleteFile(List<String> filesNo) throws BizException;
   
   Map<String, Object> searchFile (String fileNo) throws BizException;
   
   List<Map<String, Object>> searchFile (List<String> filesNo) throws BizException;
}