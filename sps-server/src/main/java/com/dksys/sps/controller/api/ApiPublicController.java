package com.dksys.sps.controller.api;

import com.dksys.sps.api.domain.ApiRtnMsg;
import com.dksys.sps.exception.BizException;
import com.dksys.sps.service.ProposalService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

import org.springframework.core.io.FileUrlResource;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriUtils;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Map;

import javax.servlet.http.HttpServletResponse;

@Log4j2
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/public")
public class ApiPublicController {

    private final ProposalService service;

    //파일 다운로드 
    @RequestMapping("/download.sp")
    public ResponseEntity<Resource> download(HttpServletResponse response, @RequestParam Map<String, Object> param) throws BizException, IOException {
        // 직접 파일 정보를 변수에 저장해 놨지만, 이 부분이 db에서 읽어왔다고 가정한다.
    	
    	
		//this.service.download(response, paramMap);
 		
		Map<String, Object> fileInfo = this.service.getFileInfo(param);
	   	 
		String serverFilePath = (String) fileInfo.get("serverFilePath");
        String saveFileName = (String)fileInfo.get("serverFileNm");
	    String originalFileName = (String)fileInfo.get("originNm"); 
	    
		/*String serverFilePath = "C:\\WAS\\JEUS\\she_files\\sps\\files\\20230718\\";
	    String originalFileName = "test.PNG";    
       String saveFileName = "test.PNG";*/
	       
	       
	       
	    System.out.println("serverFilePath + File.separator + saveFileName=="+serverFilePath + File.separator + saveFileName);
	       
	    UrlResource resource = null;
        try {
            resource = new FileUrlResource(serverFilePath + File.separator + saveFileName);
            //resource = new FileUrlResource(serverFilePath + saveFileName);
        } catch (MalformedURLException e) {
            e.printStackTrace();
            log.error("파일 다운로드 중 오류가 발생하였습니다.", e);
            return ResponseEntity.notFound().build();
        }

	    System.out.println("완료=="+resource);
	       

        String encodedFileName = UriUtils.encode(originalFileName, StandardCharsets.UTF_8);
        String contentDisposition = "attachment; filename=\"" + encodedFileName + "\"";
        return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, contentDisposition).body(resource);
        
         
    }
    
    
    // 모바일 앱 > 버전 조회 API
    @RequestMapping("/v1/getAppInfo.sp")
    public ApiRtnMsg getAppInfo() throws BizException {
        ApiRtnMsg<Map<String, String>> rtnMsg = new ApiRtnMsg<>();
        rtnMsg.setRtnData(this.service.getAppInfo());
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
