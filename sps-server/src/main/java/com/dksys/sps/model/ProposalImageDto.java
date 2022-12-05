package com.dksys.sps.model;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@NoArgsConstructor
@Data
public class ProposalImageDto {

    // private Long id;
    private String serverFilePath;
    private String serverFileNm;
    private String extNm;
    private Date createDt;
    private String createId;
    private Date updateDt;
    private String updateId;

}
