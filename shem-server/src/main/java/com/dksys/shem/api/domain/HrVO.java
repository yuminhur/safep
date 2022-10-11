package com.dongkuk.eim.api.domain;

import lombok.Data;

@Data
public class HrVO
{
	private String empSrchYn;
	private String resMsg;
	private String empNo;
	private String sexCd;
	private String sexNm;
	private String brthDt;
	private String joinDt;
	private String jobDivCd;
	private String jobDivNm;
}
