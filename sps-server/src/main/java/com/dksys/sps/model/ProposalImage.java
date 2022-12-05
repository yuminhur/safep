package com.dksys.sps.model;

import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.Date;

@Data
@NoArgsConstructor
// @NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "PROPOSAL_IMAGE")
public class ProposalImage {

    @Id
    @Column(name = "IMAGE_ID")  // 컬럼 지정
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "proposalImageSeqGen")
    @SequenceGenerator(sequenceName = "SEQ_PROPOSAL_IMAGE", name = "proposalImageSeqGen", allocationSize = 1)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PROPOSAL_ID")
    private Proposal proposal;

    //    @NotNull
    @Column(name = "SERVER_FILE_PATH")
    private String serverFilePath;

    //    @NotNull
    @Column(name = "SERVER_FILE_NM")
    private String serverFileNm;

    //    @NotNull
    @Column(name = "EXT_NM")
    private String extNm;

    //    @NotNull
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "CREATE_DT")
    private Date createDt;

//    @NotNull
    @Column(name = "CREATE_ID", columnDefinition = "VARCHAR(50)")
    private String createId;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "UPDATE_DT")
    private Date updateDt;

    @Column(name = "UPDATE_ID", columnDefinition = "VARCHAR(50)")
    private String updateId;

}
