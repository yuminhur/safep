package com.dksys.shem.web.srvy.service;

import com.dksys.shem.exception.BizException;

public interface SrvyPublicApiService {

    int hasIncompleteSurveyForUser(String userId) throws BizException;

}
