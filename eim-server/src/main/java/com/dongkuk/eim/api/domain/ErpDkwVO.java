package com.dongkuk.eim.api.domain;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;

@Data
@Component
@ConfigurationProperties("sap.dkw")
public class ErpDkwVO
{
	private String host;
	private String sysnr;
	private String lang;
	private String client;
	private String user;
	private String passwd;
}
