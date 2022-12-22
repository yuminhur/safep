package com.dksys.sps.model;

import lombok.Data;

@Data
public class BaseVO {

    private String paging = "N";
    private Integer pageCount = 10;
    private Integer currentPageNo = 0;

    private String regUserId;
    private String uptUserId;

}
