package com.dksys.sps.model;

import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
@NoArgsConstructor
// @NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "PROPOSAL")
public class Proposal {

    @Id
    @Column(name = "PROPOSAL_ID")  // 컬럼 지정
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "proposalSeqGen")
    @SequenceGenerator(sequenceName = "SEQ_PROPOSAL", name = "proposalSeqGen", allocationSize = 1)
    private Long id;

    // 신고 이미지
    @OneToMany(mappedBy = "proposal", cascade = CascadeType.ALL)
    private List<ProposalImage> beforeImages = new ArrayList<>();

    // 조치 이미지
    @OneToMany(mappedBy = "proposal", cascade = CascadeType.ALL)
    private List<ProposalImage> afterImages = new ArrayList<>();

    @NotNull
    @Column(name = "USER_ID", columnDefinition = "VARCHAR(50)")
    private String userId;

    @NotNull
    @Column(name = "USER_NM", columnDefinition = "VARCHAR(100)")
    private String userNm;

    @Column(name = "EMP_NO", columnDefinition = "VARCHAR(50)")
    private String empNo;

    @Column(name = "COM_ORG_ID", columnDefinition = "VARCHAR(50)")
    private String comOrgId;

    @Column(name = "ORG_ID", columnDefinition = "VARCHAR(50)")
    private String orgId;

    @Column(name = "ORG_NM", columnDefinition = "VARCHAR(200)")
    private String orgNm;

    @NotNull
    @Column(name = "STATUS_CD", columnDefinition = "CHAR(4)")
    private String statusCd;

    @NotNull
    @Column(name = "TEAM_NM", columnDefinition = "NVARCHAR(100)")
    private String teamNm;

    @NotNull
    @Column(name = "CONTACT_NUMBER", columnDefinition = "VARCHAR(40)")
    private String contactNumber;

    @NotNull
    @Column(name = "PRPS_TYPE_CD", columnDefinition = "CHAR(2)")
    private String prpsTypeCd;

    @NotNull
    @Column(name = "PLACE1_CD", columnDefinition = "CHAR(4)")
    private String place1Cd;

    @NotNull
    @Column(name = "PLACE2_CD", columnDefinition = "CHAR(4)")
    private String place2Cd;

    @Column(name = "PLACE_DETAIL", columnDefinition = "NVARCHAR(200)")
    private String placeDetail;

    @NotNull
    @Column(name = "TITLE", columnDefinition = "NVARCHAR(200)")
    private String title;

    @NotNull
    @Column(name = "CONTENT", columnDefinition = "NVARCHAR(4000)")
    private String content;

    @NotNull
    @Column(name = "REG_DT", columnDefinition = "CHAR(14)")
    private String regDt;

    @NotNull
    @Column(name = "DEL_YN", columnDefinition = "CHAR(1)")
    private String delYn;

    @NotNull
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "CREATE_DT")
    private Date createDt;

    @NotNull
    @Column(name = "CREATE_ID", columnDefinition = "VARCHAR(50)")
    private String createId;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "UPDATE_DT")
    private Date updateDt;

    @Column(name = "UPDATE_ID", columnDefinition = "VARCHAR(50)")
    private String updateId;

}
