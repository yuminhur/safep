package com.dksys.sps.controller.api;

import com.dksys.sps.api.domain.RtnMsg;
import com.dksys.sps.api.domain.SessionVO;
import com.dksys.sps.exception.BizException;
import com.dksys.sps.service.ProposalService;
import com.dksys.sps.util.GEUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Log4j2
@RequiredArgsConstructor
@RestController
@RequestMapping("/sps/api/proposal")
public class PrpsApiController {

    private final ProposalService service;

//    @RequestMapping("/sps/api/prpsReg/searchPrpsRegInfo.sp")
//    public RtnMsg<Map<String, Object>> searchPrpsRegInfo(@RequestBody Map<String, Object> params) throws BizException {
//        Map<String, Object> rtnMap = new HashMap<>();
//        rtnMap.put("prpsRegInfo", prpsRegService.searchPrpsRegInfo(params));
//
//        RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
//        rtnMsg.setRtnData(rtnMap);
//
//        return rtnMsg;
//    }
//
//    @RequestMapping("/sps/prps/prpsReg/deletePrpsRegInfo.sp")
//    public RtnMsg<Map<String, Object>> deletePrpsRegInfo(@RequestBody Map<String, Object> params) throws BizException {
//        prpsRegService.deletePrpsRegInfo(params);
//        RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
//        return rtnMsg;
//    }

    @Operation(summary = "신고 등록", description = "신고 등록하기(저장)")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "OK !!"),
            @ApiResponse(responseCode = "400", description = "BAD REQUEST !!"),
            @ApiResponse(responseCode = "404", description = "NOT FOUND !!"),
            @ApiResponse(responseCode = "500", description = "INTERNAL SERVER ERROR !!")
    })
    @PostMapping(value = "register.sp")
    public RtnMsg<Map<String, Object>> register(@RequestParam Map<String, Object> paramMap, @RequestPart MultipartFile[] images) throws BizException {

//        LocalDateTime now = LocalDateTime.now(ZoneId.of("Asia/Seoul"));
//        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
//        String nowText = now.format(dtf);

        SessionVO session = GEUtil.getSessionVO();

        log.debug("#### 신고 등록 session: {}", session);

        Date now = new Date();

        paramMap.put("statusCd", "0100");
        paramMap.put("regDt", now);
        paramMap.put("delYn", "N");
        paramMap.put("createDt", now);
        paramMap.put("createId", session.getUserId());

        log.debug("#### 신고 등록 paramMap: \n{}", paramMap);

        this.service.register(paramMap, images);

        RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
        return rtnMsg;
    }

    // 신고 현황 > 목록 조회
    @GetMapping(value = "getList.sp")
    public RtnMsg<Map<String, Object>> getList(@RequestParam Map<String, Object> paramMap) throws BizException {
        log.debug("#### 신고 현황 > 목록 조회 param: {}", paramMap);

        RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
        Map<String, Object> rtnMap = new HashMap<>();

        List<Map<String, Object>> resultList = this.service.getList(paramMap);

        if (resultList.isEmpty()) {
            throw new BizException("ECOM025");
        } else {
            if ("Y".equals(paramMap.get("paging"))) {
                rtnMsg.setTotalCount(this.service.getListTotalCount(paramMap));
            }
        }

        rtnMap.put("resultList", resultList);
        rtnMsg.setRtnData(rtnMap);
        return rtnMsg;
    }

}
