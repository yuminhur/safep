package com.dksys.sps.model;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@NoArgsConstructor
@Data
public class ProposalDto {

    private Long id;
    private String userId;
    private String userNm;
    private String empNo;
    private String comOrgId;
    private String orgId;
    private String orgNm;
    private String statusCd;
    private String teamNm;
    private String contactNumber;
    private String prpsTypeCd;
    private String place1Cd;
    private String place2Cd;
    private String placeDetail;
    private String title;
    private String content;
    private String regDt;
    private String delYn;
    private Date createDt;
    private String createId;
    private Date updateDt;
    private String updateId;

    private List<ProposalImageDto> beforeImages;
    private List<ProposalImageDto> afterImages;

}
