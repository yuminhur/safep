package com.dksys.shem.web.cmon.vo;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;

@Data
@Component
@ConfigurationProperties("sap.dks")
public class ErpVO
{
	private String host;
	private String sysnr;
	private String lang;
	private String client;
	private String user;
	private String passwd;
}
