package com.dongkuk.eim.modules.mail;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;

@Data
//@Component
//@ConfigurationProperties("mail.stmp")
public class SenderMailVO
{
	private String host;
	private String port;
	private String auth;
	private String sslEnable;
	private String sslTrust;
	private String starttls;
	private String debug;
	private String senderId;
	private String senderAddr;
	private String senderPw;
}