package com.dksys.shem.web.prps.vo;

import lombok.Data;

@Data
public class TbSpsPrcsStatHistVO
{
	private String prpsNo;
	private int seq;
	private String prevSeq;
	private String prevPrcsStatCd;
	private String prcsStatCd;
	private String prcsStatNm;
	private String creatUserId;
	private String updateUserId;
}
