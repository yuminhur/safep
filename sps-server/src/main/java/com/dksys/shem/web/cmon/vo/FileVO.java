package com.dksys.shem.web.cmon.vo;

import java.util.Map;

import org.springframework.web.multipart.MultipartFile;

import lombok.Data;

@Data
public class FileVO {
	
	   private String sysDivCd;      // SPS/SES/SHEM
	   private String subDiv;          // SPS - PRPS/
	   private String imgTypeCd;
	   private MultipartFile[] files;
	   
//	   private Map<String, Object> params;
}
