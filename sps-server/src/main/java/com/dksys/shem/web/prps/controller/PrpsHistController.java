package com.dksys.shem.web.prps.controller;

import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.dksys.shem.api.domain.RtnMsg;
import com.dksys.shem.exception.BizException;
import com.dksys.shem.web.prps.service.PrpsHistService;
import com.dksys.shem.web.prps.vo.TbSpsAltnHistVO;
import com.dksys.shem.web.prps.vo.TbSpsAprvHistVO;
import com.dksys.shem.web.prps.vo.TbSpsGradChngHistVO;
import com.dksys.shem.web.prps.vo.TbSpsPrcsStatHistVO;

@RestController
public class PrpsHistController
{
	private final Logger log = LogManager.getLogger(this.getClass());
	
	@Autowired
	private PrpsHistService prpsHistService; 
	
	@PostMapping("/sps/prps/prpsHist/searchPrcsHist.sp")
	public RtnMsg searchPrcsHist(@RequestBody TbSpsPrcsStatHistVO params) throws BizException {
		
		List<Map<String, String>> list = prpsHistService.selectTbSpsPrcsStatHistList(params);
		
		RtnMsg rtnMsg = new RtnMsg();
		rtnMsg.setRtnData(list);
		return rtnMsg;
	}

	@PostMapping("/sps/prps/prpsHist/searchGrdeHist.sp")
	public RtnMsg searchGrdeHist(@RequestBody TbSpsGradChngHistVO params) throws BizException {
		
		List<Map<String, String>> list = prpsHistService.selectTbSpsGradChngHistList(params);
		
		RtnMsg rtnMsg = new RtnMsg();
		rtnMsg.setRtnData(list);
		return rtnMsg;
	}
	
	@PostMapping("/sps/prps/prpsHist/searchAprvHist.sp")
	public RtnMsg searchAprvHist(@RequestBody TbSpsAprvHistVO params) throws BizException {
		
		List<Map<String, String>> list = prpsHistService.selectTbSpsAprvHistList(params);
		
		RtnMsg rtnMsg = new RtnMsg();
		rtnMsg.setRtnData(list);
		return rtnMsg;
	}
	
	@PostMapping("/sps/prps/prpsHist/searchAltnHist.sp")
	public RtnMsg searchAltnHist(@RequestBody TbSpsAltnHistVO params) throws BizException {
		
		List<Map<String, String>> list = prpsHistService.selectTbSpsAltnHistList(params);
		
		RtnMsg rtnMsg = new RtnMsg();
		rtnMsg.setRtnData(list);
		return rtnMsg;
	}
}
