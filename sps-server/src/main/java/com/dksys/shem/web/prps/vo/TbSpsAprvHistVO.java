package com.dksys.shem.web.prps.vo;

import lombok.Data;

@Data
public class TbSpsAprvHistVO
{
	private String prpsNo;
	private int seq;
	private String prevSeq;
	private String prevPrcsStatCd;
	private String prcsStatCd;
	private String prcsStatNm;
	private String aprvStatCd;
	private String aprvStatNm;
	private String aprvUserId;
	private String aprvUserNm;
	private String aprvDt;
	private String resn;
	private String creatUserId;
	private String updateUserId;
}
