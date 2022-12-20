package com.dksys.sps.controller.api;

import com.dksys.sps.api.domain.ApiPagingRtnMsg;
import com.dksys.sps.api.domain.ApiRtnMsg;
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
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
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

    @RequestMapping("/sendEmail.sp")
    public RtnMsg<Map<String, Object>> sendEmail(@RequestBody Map<String, Object> params) throws BizException {
        Map<String, Object> rtnMap = new HashMap<>();

        RestTemplate restTemplate = new RestTemplate();

        Map<String, Object> param = new HashMap<>();
        param.put("sysDivCd", "SPS");
        param.put("userId", "jungwoo.lee.ptn");
        param.put("email", "jungwoo.lee.ptn@dongkuk.com");

        String url = "http://localhost:8300/api/v1/sendEmail.sm";
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(param, headers);
        ResponseEntity<String> res = restTemplate.postForEntity(url, entity, String.class);
        System.out.println(res.getBody());
        System.out.println(res.getStatusCodeValue());

        RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
        rtnMsg.setRtnData(rtnMap);
        return rtnMsg;
    }

    @Operation(summary = "신고 등록", description = "신고 등록하기(저장)")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "OK !!"),
            @ApiResponse(responseCode = "400", description = "BAD REQUEST !!"),
            @ApiResponse(responseCode = "404", description = "NOT FOUND !!"),
            @ApiResponse(responseCode = "500", description = "INTERNAL SERVER ERROR !!")
    })
    @PostMapping(value = "register.sp")
    public ApiRtnMsg<Map<String, Object>> register(@RequestParam Map<String, Object> paramMap, @RequestPart MultipartFile[] images) throws BizException {

//        LocalDateTime now = LocalDateTime.now(ZoneId.of("Asia/Seoul"));
//        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
//        String nowText = now.format(dtf);

        SessionVO session = GEUtil.getSessionVO();

        log.debug("#### 신고 등록 session: {}", session);

        Date now = new Date();

        paramMap.put("statusCd", "0200");
        paramMap.put("regDt", now);
        paramMap.put("delYn", "N");
        paramMap.put("createDt", now);

        paramMap.put("userId", session.getUserId());
//        paramMap.put("userNm", session.getEmpNm());
//        paramMap.put("empNo", session.getEmpNo());
//        paramMap.put("comOrgId", session.getComOrgId());
//        paramMap.put("orgId", session.getOrgId());

        log.debug("#### 신고 등록 paramMap: \n{}", paramMap);

        this.service.register(paramMap, images);

        ApiRtnMsg<Map<String, Object>> rtnMsg = new ApiRtnMsg<>();
        return rtnMsg;
    }

    // 신고 현황 > 진행스텝 현황 조회
    @PostMapping("getStepStatus.sp")
    public ApiRtnMsg<Map<String, Object>> getStepStatus(@RequestBody Map<String, Object> paramMap) throws BizException {
        SessionVO session = GEUtil.getSessionVO();
        paramMap.put("userId", session.getUserId());
        log.debug("#### 신고 현황 > 진행스텝 현황 조회 param: {}", paramMap);

        ApiRtnMsg<Map<String, Object>> rtnMsg = new ApiRtnMsg<>();
        Map<String, Object> rtnMap = this.service.getStepStatus(paramMap);
        rtnMsg.setRtnData(rtnMap);
        return rtnMsg;
    }


    // 신고 현황 > 목록 조회
    @PostMapping("getList.sp")
    public ApiPagingRtnMsg<Map<String, Object>> getList(@RequestBody Map<String, Object> paramMap) throws BizException {
        SessionVO session = GEUtil.getSessionVO();
        paramMap.put("userId", session.getUserId());
        log.debug("#### 신고 현황 > 목록 조회 param: {}", paramMap);

        ApiPagingRtnMsg<Map<String, Object>> rtnMsg = new ApiPagingRtnMsg<>();
        Map<String, Object> rtnMap = new HashMap<>();

        List<Map<String, Object>> resultList = this.service.getList(paramMap);

        if (resultList.isEmpty()) {
            rtnMsg.setTotalCount(0);
        } else {
            rtnMsg.setTotalCount(this.service.getListTotalCount(paramMap));
        }

        rtnMap.put("resultList", resultList);
        rtnMsg.setRtnData(rtnMap);
        return rtnMsg;
    }

    // 신고 현황 > 상세 팝업 > 상세 정보 조회
    @PostMapping("getDetail.sp")
    public ApiRtnMsg<Map<String, Object>> getDetail(@RequestBody Map<String, Object> paramMap) throws BizException {
        SessionVO session = GEUtil.getSessionVO();
        paramMap.put("userId", session.getUserId());
        log.debug("#### 신고 현황 > 상세 팝업 > 상세 정보 조회 param: {}", paramMap);

        ApiRtnMsg<Map<String, Object>> rtnMsg = new ApiRtnMsg<>();
        Map<String, Object> rtnMap = new HashMap<>();
        rtnMap.put("detail", this.service.getDetail(paramMap));
        rtnMsg.setRtnData(rtnMap);
        return rtnMsg;
    }

    // 신고 현황 > 상세 팝업 > 신고 철회
    @PostMapping("withdraw.sp")
    public ApiRtnMsg<Map<String, Object>> withdraw(@RequestBody Map<String, Object> paramMap) throws BizException {
        ApiRtnMsg<Map<String, Object>> rtnMsg = new ApiRtnMsg<>();
        Map<String, Object> rtnMap = new HashMap<>();

        this.service.withdraw(paramMap);

        rtnMsg.setRtnData(rtnMap);
        return rtnMsg;
    }

    // 신고 현황 > 상세 팝업 > 미승인
    @PostMapping("refuse.sp")
    public ApiRtnMsg<Map<String, Object>> refuse(@RequestBody Map<String, Object> paramMap) throws BizException {
        ApiRtnMsg<Map<String, Object>> rtnMsg = new ApiRtnMsg<>();
        Map<String, Object> rtnMap = new HashMap<>();

        this.service.refuse(paramMap);

        rtnMsg.setRtnData(rtnMap);
        return rtnMsg;
    }

    // 신고 현황 > 상세 팝업 > 조치부서 배정
    @PostMapping("updateActionOrg.sp")
    public ApiRtnMsg<Map<String, Object>> updateActionOrg(@RequestBody Map<String, Object> paramMap) throws BizException {
        log.debug("#### 신고 현황 > 상세 팝업 > 조치부서 배정 param: {}", paramMap);

        ApiRtnMsg<Map<String, Object>> rtnMsg = new ApiRtnMsg<>();
        Map<String, Object> rtnMap = new HashMap<>();

        this.service.updateActionOrg(paramMap);

        rtnMsg.setRtnData(rtnMap);
        return rtnMsg;
    }

    // 신고 현황 > 상세 팝업 > 조치자 배정
    @PostMapping("updateActionUser.sp")
    public ApiRtnMsg<Map<String, Object>> updateActionUser(@RequestBody Map<String, Object> paramMap) throws BizException {
        log.debug("#### 신고 현황 > 상세 팝업 > 조치자 배정 param: {}", paramMap);

        ApiRtnMsg<Map<String, Object>> rtnMsg = new ApiRtnMsg<>();
        Map<String, Object> rtnMap = new HashMap<>();

        this.service.updateActionUser(paramMap);

        rtnMsg.setRtnData(rtnMap);
        return rtnMsg;
    }

    // 조치내용 등록
    @PostMapping(value = "updateActionDetail.sp")
    public ApiRtnMsg<Map<String, Object>> updateActionDetail(@RequestParam Map<String, Object> paramMap, @RequestPart MultipartFile[] images) throws BizException {
        log.debug("#### 조치내용 등록 paramMap: \n{}", paramMap);

        this.service.updateActionDetail(paramMap, images);

        ApiRtnMsg<Map<String, Object>> rtnMsg = new ApiRtnMsg<>();
        return rtnMsg;
    }

    @PostMapping(value = "updateActionOrgApproved.sp")
    public ApiRtnMsg<Map<String, Object>> updateActionOrgApproved(@RequestBody Map<String, Object> paramMap) throws BizException {
        this.service.updateActionOrgApproved(paramMap);

        ApiRtnMsg<Map<String, Object>> rtnMsg = new ApiRtnMsg<>();
        return rtnMsg;
    }

    @PostMapping(value = "updateCompleted.sp")
    public ApiRtnMsg<Map<String, Object>> updateCompleted(@RequestBody Map<String, Object> paramMap) throws BizException {
        this.service.updateCompleted(paramMap);

        ApiRtnMsg<Map<String, Object>> rtnMsg = new ApiRtnMsg<>();
        return rtnMsg;
    }

}
