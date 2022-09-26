package com.dksys.shem.web.cmon.vo;

import lombok.Data;

@Data
public class NotiVO 
{
	private String tmplNo;
	private String notiTypeCd;	//메일,봇,알림톡
	private String notiDivCd;	//어떤
	private String tmplTitl;
	private String tmplCntn;
	private String tmplDesc;
}
