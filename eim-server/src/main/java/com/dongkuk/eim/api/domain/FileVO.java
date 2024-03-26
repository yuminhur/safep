package com.dongkuk.eim.api.domain;

import lombok.Data;

@Data
public class FileVO {

	private int fileSeq;  
	private String fileGroupCodeCd;
	private String fileGroupKey;
	private String originalFileName;
	private String serverFileName;
	private String serverFilePath;
	private String extName;
	private String useYesNo;
	private String deleteYesNo;
	private String createDateTime;
	private String createId;
	private String updateDateTime;
	private String updateId;

  

}
