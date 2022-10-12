package com.dksys.shem.api.feign.client;

import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.dksys.shem.exception.BizException;
import com.dksys.shem.web.cmon.vo.FileVO;

//@FeignClient(name="shem-server", url="http://10.90.9.44:8300"/*, fallback=CustomFeignError.class*/ )
//@FeignClient(name="${feign.name}", url="${feign.url}"/*, fallback=CustomFeignError.class*/ )
//@FeignClient(name="shem-server", url="http://${feign.url}")
@FeignClient(name = "shem-server", url = "http://localhost:8300")
public interface ShemMainFeignClient {
	
//	@RequestMapping(method = RequestMethod.POST, value = "/testFeign.sm")
//	Map<String, Object> testFeign() throws BizException;
//	
//	@RequestMapping(method = RequestMethod.POST, value = "/testFeign2.sm")
//	Map<String, Object> testFeign2(@RequestBody Map<String, Object> params) throws BizException;
//	@Headers("Content-Type: application/json")
//	String testFeign2(@RequestParam String params) throws BizException;	
	
	
	
	
	@RequestMapping(method = RequestMethod.POST, value = "/V1/filesUpload.sm")
	Map<String, Object> filesUpload(@RequestBody FileVO files) throws BizException;

}
