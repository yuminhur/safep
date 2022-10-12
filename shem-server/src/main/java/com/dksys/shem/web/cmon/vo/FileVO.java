package com.dksys.shem.web.cmon.vo;

import java.util.List;
import org.springframework.web.multipart.MultipartFile;

import lombok.Data;

@Data
public class FileVO {
	
	private List<MultipartFile> files;
	private String field1;
	private String field2;
	private String field3;

}
