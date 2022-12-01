package com.dksys.shem.web.cmon.controller;

import com.dksys.shem.api.domain.RtnMsg;
import com.dksys.shem.exception.BizException;
import com.dksys.shem.web.cmon.service.CmonService;
import lombok.extern.log4j.Log4j2;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Log4j2
@RestController
public class CmonController {

    @Autowired
    private CmonService cmonService;

    @RequestMapping("/ses/cmon/searchOrgTree.sm")
    public RtnMsg searchOrgTree(Map<String, String> params) throws BizException {
        List<Map<String, String>> orgTree = cmonService.searchOrgTree(params);

        RtnMsg vo = new RtnMsg();
        vo.setRtnData(orgTree);

        return vo;
    }

    @RequestMapping("/ses/cmon/searchOrgPersonTree.sm")
    public RtnMsg searchOrgPersonTree(Map<String, String> params) throws BizException {
        List<Map<String, String>> orgTree = cmonService.searchOrgPersonTree(params);

        RtnMsg vo = new RtnMsg();
        vo.setRtnData(orgTree);

        return vo;
    }

    @RequestMapping("/cmon/code/searchCmonCdList.sm")
    public RtnMsg searchCmonCdList(@RequestBody Map<String, String> params) throws BizException {
        List<Map<String, String>> result = cmonService.searchCmonCdList(params);

        Map<String, Object> rtnMap = new HashMap<>();
        rtnMap.put("result", result);

        RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<Map<String, Object>>();
        rtnMsg.setRtnData(rtnMap);

        return rtnMsg;
    }
}
