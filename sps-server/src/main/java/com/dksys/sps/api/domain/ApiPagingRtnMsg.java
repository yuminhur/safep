package com.dksys.sps.api.domain;

import lombok.Data;

@Data
public class ApiPagingRtnMsg<T> extends ApiRtnMsg {
    private int totalCount = 0;
}
