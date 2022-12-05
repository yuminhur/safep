package com.dksys.sps.api.feign.client;

import com.dksys.sps.api.domain.RtnMsg;
import com.dksys.sps.config.FeignConfig;
import com.dksys.sps.exception.BizException;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

@FeignClient(name="shem-server", url="${feign.url}", configuration = FeignConfig.class)
public interface ShemMainFeignClient {
	
	@RequestMapping(method = RequestMethod.POST, value = "/V1/filesUpload.sm", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	RtnMsg<List<String>> filesUpload(@RequestPart MultipartFile[] files													  
								  , @RequestParam String sysDivCd
								  , @RequestParam String subDiv
								 	) throws BizException;	

	@GetMapping(value = "/V1/searchFileInfo.sm")
	RtnMsg<Map<String, Object>> searchFileInfo(@RequestParam String filesNo) throws BizException;
	
	@RequestMapping(method = RequestMethod.POST, value = "/V1/searchFile.sm")
	RtnMsg<Map<String, Object>> searchFile(@RequestParam List<String> filesNo) throws BizException;
	
	@RequestMapping(method = RequestMethod.POST, value = "/V1/deleteFiles.sm")
	RtnMsg<Map<String, Object>> deleteFiles(@RequestParam List<String> filesNo) throws BizException;	

}
