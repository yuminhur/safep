package com.dksys.sps.web.stat.controller;

import com.dksys.sps.api.domain.RtnMsg;
import com.dksys.sps.exception.BizException;
import com.dksys.sps.web.stat.service.PrpsStatService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/sps")
public class PrpsStatController {

    private final Logger log = LogManager.getLogger(this.getClass());

    @Autowired
    private PrpsStatService prpsStatService;

    //제안현황 조회
    @RequestMapping("/stat/prpsStat/searchPrpsStat.sp")
    public RtnMsg<Map<String, Object>> searchPrpsStat(@RequestBody Map<String, Object> params) throws BizException {

        RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
        Map<String, Object> rtnMap = new HashMap<>();
        List<Map<String, Object>> resultList = prpsStatService.searchPrpsStat(params);

        if (resultList.size() == 0) {
            throw new BizException("ECOM025");
        } else {
            if ("Y".equals(params.get("paging"))) {
                rtnMsg.setTotalCount(prpsStatService.searchPrpsStatTotalCount(params));
            }
        }
        rtnMap.put("resultList", resultList);
        rtnMsg.setRtnData(rtnMap);

        return rtnMsg;
    }

}
