package com.dksys.shem.web.cmon.vo;

import java.util.Map;

import lombok.Data;

@Data
public class NotiVO 
{
	private int notiNo;
	private String tmplNo;
	private String sysDivCd;	//SES/SPS
	private String notiTypeCd;	//메일,봇,알림톡
	private String trgtUserId;
	private String jobDivCd;
	private String trgtCntc;
	private String notiDivCd;	//
	private String tmplTitl;
	private String tmplCntn;
	private String tmplDesc;
	private String sendYn;
	private String rsltStatCd;
	private String rsltMsg;
	private String creatUserId;
	private String updateUserId;
	
	private Map<String, String> params;
}
