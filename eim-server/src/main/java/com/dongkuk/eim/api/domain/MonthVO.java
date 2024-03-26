package com.dongkuk.eim.api.domain;

import java.util.List;

import lombok.Data;

@Data
public class MonthVO {

	private int month;  
	private String year;
	private String dataText;
	private String dataType;
	private String indexSeq;
	private char registerType;
	private String userId;
	
	private List<MonthVO> monthList; 
  
}
