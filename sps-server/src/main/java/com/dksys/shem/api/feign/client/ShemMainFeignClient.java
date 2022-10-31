package com.dksys.shem.api.feign.client;

import java.util.List;
import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;

import com.dksys.shem.api.domain.RtnMsg;
import com.dksys.shem.config.FeignConfig;
import com.dksys.shem.exception.BizException;

/*@EnableFeignClients(basePackages = "com.dksys.shem.api.feign.client")
@Configuration*/
//@FeignClient(name="${feign.name}", url="${feign.url}"/*, fallback=CustomFeignError.class*/ )
@FeignClient(name="shem-server", url="${feign.url}", configuration = FeignConfig.class)
//@ComponentScan
public interface ShemMainFeignClient {
	
	@RequestMapping(method = RequestMethod.POST, value = "/V1/filesUpload.sm", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	RtnMsg<List<String>> filesUpload(@RequestPart MultipartFile[] files													  
								  , @RequestParam String sysDivCd
								  , @RequestParam String subDiv
								 	) throws BizException;
	
	@RequestMapping(method = RequestMethod.POST, value = "/V1/searchFile.sm")
	RtnMsg<Map<String, Object>> searchFile(@RequestParam List<String> filesNo) throws BizException;

	@GetMapping(value = "/V1/searchFileInfo.sm")
	RtnMsg<Map<String, Object>> searchFileInfo(@RequestParam String filesNo) throws BizException;
	
//	@Headers("Content-Type: application/json")
//	@RequestMapping(method = RequestMethod.POST, value = "/V1/searchFileTest.sm", consumes = MediaType.APPLICATION_JSON_VALUE)
//	RtnMsg<Map<String, Object>> searchFileTest(@RequestParam String filesNo) throws BizException;
	
	@RequestMapping(method = RequestMethod.POST, value = "/V1/searchFileTest.sm", consumes = MediaType.APPLICATION_JSON_VALUE)
	RtnMsg<Map<String, Object>> searchFileTest(@RequestBody Map<String, Object> params) throws BizException;
	
	@RequestMapping(method = RequestMethod.POST, value = "/V1/searchFileTest.sm", consumes = MediaType.APPLICATION_JSON_VALUE)
	RtnMsg<Map<String, Object>> searchFileFeign(@RequestBody Map<String, Object> params) throws BizException;
	
	@RequestMapping(method = RequestMethod.POST, value = "/V1/deleteFiles.sm", consumes = MediaType.APPLICATION_JSON_VALUE)
	RtnMsg<Map<String, Object>> deleteFiles(@RequestParam List<String> filesNo) throws BizException;
	
//	@RequestMapping(method = RequestMethod.POST, value = "/V1/filesUpload.sm", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
//	RtnMsg<List<String>> filesUploadTest(@ModelAttribute FileVO files) throws BizException;

}
