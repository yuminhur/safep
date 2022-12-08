package com.dksys.sps.api.domain;

import lombok.Data;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.io.Serializable;
import java.util.List;

@Data
public class SessionVO implements Serializable {

    private static final long serialVersionUID = -6879974319831987454L;

    private String comOrgId;
    private String orgId;
    private String userId;
    private String clntId;
    private String empNo;
    private String empNm;

    private List<SimpleGrantedAuthority> roleList;

}
