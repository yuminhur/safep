package com.dongkuk.eim.api.domain;

import java.io.Serializable;
import java.util.List;

import org.springframework.security.core.authority.SimpleGrantedAuthority;

import lombok.Data;

@Data
public class SessionVO implements Serializable {

	private static final long serialVersionUID = -6879974319831987454L;

	private String userId;
	private String clntId;
	private String empNo;
	private String empNm;
	private String orgId;
	private String comOrgId; 
	
	private List<SimpleGrantedAuthority> roleList;
}
