package com.dksys.sps.api.domain;

import lombok.Getter;
import lombok.Setter;

import java.util.Map;

@Setter
@Getter
public class RtnMsg<T> {

    private String rtnCd = "00";
    private String rtnMsg = "";
    private T rtnData;

    private String paging = "N";
    private int totalCount = 0;
    private int rowCount = 30;
    private int currentPage = 0;
    private int currentIndex = 0;

    public void setRtnData(T rtnData, Object params) {
        this.rtnData = rtnData;
        if (params != null) {
            if (params instanceof Map) {
                Map paramMap = (Map) params;
                if (paramMap.get("paging") != null) {
                    rowCount = paramMap.get("rowCount") == null ? 30 : Integer.parseInt(String.valueOf(paramMap.get("rowCount")));
                    currentPage = paramMap.get("currentPage") == null ? 0 : Integer.parseInt(String.valueOf(paramMap.get("currentPage")));
                    currentIndex = paramMap.get("currentIndex") == null ? 0 : Integer.parseInt(String.valueOf(paramMap.get("currentIndex")));
                }
            }
        }
    }

}
