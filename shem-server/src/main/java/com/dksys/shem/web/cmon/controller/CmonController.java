package com.dksys.shem.web.cmon.controller;

import com.dksys.shem.api.domain.ApiRtnMsg;
import com.dksys.shem.api.domain.RtnMsg;
import com.dksys.shem.exception.BizException;
import com.dksys.shem.modules.mail.MailService;
import com.dksys.shem.web.cmon.service.CmonService;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Log4j2
@RestController
public class CmonController {

    @Autowired
    private CmonService cmonService;

    @Autowired
    private MailService mailService;

    @PostMapping("/api/v1/sendEmail.sm")
    public void sendEmail(@RequestBody Map<String, Object> param) throws BizException {
        log.debug("#### sendEmail. param: {}", param);
        mailService.insertMail(param);
    }

    @GetMapping("/ses/cmon/searchOrgTree.sm")
    public RtnMsg searchOrgTree(@RequestParam Map<String, String> params) throws BizException {
        log.debug("테스트: {}", params);
        List<Map<String, String>> orgTree = cmonService.searchOrgTree(params);
        RtnMsg vo = new RtnMsg();
        vo.setRtnData(orgTree);
        return vo;
    }

    @GetMapping("/ses/cmon/searchOrgPersonTree.sm")
    public RtnMsg searchOrgPersonTree(@RequestParam Map<String, String> params) throws BizException {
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
    
    @RequestMapping("/cmon/code/searchCheckCodeList.sm")
    public RtnMsg searchCheckCodeList(@RequestBody Map<String, String> params) throws BizException {
        List<Map<String, String>> result = cmonService.searchCheckCodeList(params);

        Map<String, Object> rtnMap = new HashMap<>();
        rtnMap.put("result", result);

        RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<Map<String, Object>>();
        rtnMsg.setRtnData(rtnMap);

        return rtnMsg;
    }
    
     
    
    
    
    
    
    

}
