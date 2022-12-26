package com.dksys.sps.controller.api;

import com.dksys.sps.api.domain.ApiRtnMsg;
import com.dksys.sps.exception.BizException;
import com.dksys.sps.service.ProposalService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

@Log4j2
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/public")
public class ApiPublicController {

    private final ProposalService service;

    // 모바일 앱 > 버전 조회 API
    @RequestMapping("/v1/getAppInfo.sp")
    public ApiRtnMsg getAppInfo() throws BizException {
        Map<String, Object> rtnMap = new HashMap<>();
        // this.service.getAppInfo();
        rtnMap.put("version", "1.0.5");

        ApiRtnMsg<Map<String, Object>> rtnMsg = new ApiRtnMsg<>();
        rtnMsg.setRtnData(rtnMap);
        return rtnMsg;
    }

    @RequestMapping(value = "/sendMailApi.eim", method = RequestMethod.GET, produces = "application/json;charset=utf-8")
    @ResponseBody
    public String sendMailApi() throws Exception {

        String url = "http://localhost:8300/common/v1/sendMailApi.sm";
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        MultiValueMap<String, String> map = new LinkedMultiValueMap<String, String>();
        map.add("email", "first.last@example.com");

        HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<MultiValueMap<String, String>>(map, headers);
        RestTemplate restTemplate = new RestTemplate();

        ResponseEntity<String> response = restTemplate.postForEntity(url, request, String.class);
        return url;

    }


    @RequestMapping(value = "/sendMessageBotApi.eim", method = RequestMethod.GET, produces = "application/json;charset=utf-8")
    @ResponseBody
    public String sendMessageBotApi() throws Exception {

        // 파싱한 데이터를 저장할 변수
        String result = "";


        StringBuilder param = new StringBuilder();
        param.append("serviceType=SAFE");
        param.append("&msg=테스트입니다");
        param.append("&uid=41220078");
        param.append("&link=link");
        param.append("&linkText=test");

        String params = param.toString();

        try {

            //개발
            URL url = new URL("https://irisdev.dongkuk.com/covicore/api/sendMessageBot.do?" + params);

            //운영
            //URL url = new URL("https://iris.dongkuk.com/covicore/api/sendMessageBot.do?"+params);

            BufferedReader bf;
            StringBuilder sb = new StringBuilder();
            String line;


            bf = new BufferedReader(new InputStreamReader(url.openStream(), "UTF-8"));
            while ((line = bf.readLine()) != null) {
                sb.append(line);
            }

            ObjectMapper mapper = new ObjectMapper();
            Map resultMap = mapper.readValue(sb.toString(), Map.class);
            result = (String) resultMap.get("resultMsg");


        } catch (Exception e) {
            e.printStackTrace();

        }
        return result;

    }

}
