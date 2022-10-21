package com.dksys.shem.api.feign.client;

import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;

import com.dksys.shem.exception.BizException;

//@FeignClient(name="${feign.name}", url="${feign.url}"/*, fallback=CustomFeignError.class*/ )
@FeignClient(name="shem-server", url="${feign.url}")
public interface ShemMainFeignClient {
	
	@RequestMapping(method = RequestMethod.POST, value = "/V1/filesUpload.sm", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	Map<String, Object> filesUpload(@RequestPart MultipartFile[] cntnFiles													  
								  , @RequestParam String sysDivCd
								  , @RequestParam String subDiv
								  , @RequestParam String imgTypeCd
								 	) throws BizException;

}
