package com.dksys.shem.web.srvy.controller;

import com.dksys.shem.api.domain.ApiRtnMsg;
import com.dksys.shem.exception.BizException;
import com.dksys.shem.util.EncryptUtil;
import com.dksys.shem.web.srvy.service.SrvyPublicApiService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * 평가 > 공개 API
 */
@RestController
@RequestMapping("/ses/api/public")
public class SrvyPublicApiController {

    private final Logger log = LogManager.getLogger(this.getClass());

    @Autowired
    private SrvyPublicApiService publicApiService;

    /**
     * 그룹웨어에서 로그인 시 평가 독촉 팝업 정보 조회
     */
    @RequestMapping("/getGroupwareSurveyPopupInfo.ss")
    public ApiRtnMsg<Map<String, Object>> getGroupwareSurveyPopupInfo(@RequestParam String userId) throws BizException {
        String encUserId = null;
        try {
            encUserId = EncryptUtil.get3DESEncrypt(userId);
        } catch (Exception e) {
            e.printStackTrace();
        }

        int cnt = publicApiService.hasIncompleteSurveyForUser(userId);
        String comOrgId = publicApiService.getComOrgId(userId);
        String url = null;
        
        //지주사 전환링크
        if(comOrgId.equals("DKS")) {
        	url = "https://she.dongkuksteel.com/home";
        }else if(comOrgId.equals("DKW")) {
        	url = "https://she.dongkukcm.com/home";
        }else {
        	url = "https://she.dongkuk.com/home";
        }
        
        Map<String, Object> rtnMap = new HashMap<>();
        rtnMap.put("needSurvey", cnt > 0);
        rtnMap.put("encUserId", encUserId);

        rtnMap.put("url", url);
        
        
        ApiRtnMsg<Map<String, Object>> rtnMsg = new ApiRtnMsg<>();
        rtnMsg.setRtnData(rtnMap);
        return rtnMsg;
    }

}
