package com.dksys.shem.api.domain;

import lombok.Data;

@Data
public class ApiRtnMsg<T> {

    private String rtnCd = "00";
    private String rtnMsg = "";
    private T rtnData;

}
