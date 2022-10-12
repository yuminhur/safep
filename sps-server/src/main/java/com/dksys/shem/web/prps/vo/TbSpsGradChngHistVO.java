package com.dksys.shem.web.prps.vo;

import lombok.Data;

@Data
public class TbSpsGradChngHistVO
{
	private String prpsNo;
	private String seq;
	private String prevSeq;
	private String safeGradCd;
	private String safeGradNm;
	private String creatUserId;
	private String updateUserId;
}
