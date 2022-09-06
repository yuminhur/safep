package com.dksys.shem.web.stnd.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dksys.shem.api.domain.RtnMsg;
import com.dksys.shem.exception.BizException;
import com.dksys.shem.web.stnd.service.JobStrsEvlRefMngService;

@RestController
@RequestMapping("/ses")
public class JobStrsEvlRefMngController {
	@Resource(name="sqlSessionTemplate")
    private SqlSessionTemplate dao;
	
	private final Logger log = LogManager.getLogger(this.getClass());
	
	@Autowired
	private JobStrsEvlRefMngService jobStrsEvlRefMngService;
	
	//참고치기본 조회
	@RequestMapping("/stnd/jobStrsEvlRefMng/searchRefBaseList.ss")
	public RtnMsg<Map<String, Object>> searchRefBaseList(@RequestBody Map<String, Object> params) throws BizException{
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
        Map<String, Object> rtnMap = new HashMap<>();
		
        List<Map<String, Object>> refBaseList = jobStrsEvlRefMngService.searchRefBaseList(params);
        
        if(refBaseList.size()==0) 
        {
        	throw new BizException("ECOM025");
        }
	
        rtnMap.put("refBaseList", refBaseList);
        rtnMsg.setRtnData(rtnMap);
                
		return rtnMsg;
  	}
	//질문유형그룹 조회
	@RequestMapping("/stnd/jobStrsEvlRefMng/searchQustTypeGrpList.ss")
	public RtnMsg<Map<String, Object>> searchQustTypeGrpList(@RequestBody Map<String, Object> params) throws BizException{
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		Map<String, Object> rtnMap = new HashMap<>();
		
		List<Map<String, Object>> qustTypeGrpList = jobStrsEvlRefMngService.searchQustTypeGrpList(params);
		
		if(qustTypeGrpList.size()==0) 
		{
			throw new BizException("ECOM025");
		}
		rtnMap.put("qustTypeGrpList", qustTypeGrpList);
		rtnMsg.setRtnData(rtnMap);
		
		return rtnMsg;
	}
	//참고치상세 조회
	@RequestMapping("/stnd/jobStrsEvlRefMng/searchRefDetlList.ss")
	public RtnMsg<Map<String, Object>> searchRefDetlList(@RequestBody Map<String, Object> params) throws BizException{
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		Map<String, Object> rtnMap = new HashMap<>();
		
		List<Map<String, Object>> refDetlList = jobStrsEvlRefMngService.searchRefDetlList(params);
		
		if(refDetlList.size()==0) 
		{
			throw new BizException("ECOM025");
		}
		rtnMap.put("refDetlList", refDetlList);
		rtnMsg.setRtnData(rtnMap);
		
		return rtnMsg;
	}
	//참고치기본 저장
	@RequestMapping("/stnd/jobStrsEvlRefMng/saveRefBaseList.ss")
	public RtnMsg<Map<String, Object>> saveRefBaseList(@RequestBody Map<String, Object> params) throws BizException{
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		jobStrsEvlRefMngService.saveRefBaseList(params);
			
		return rtnMsg;
	}
	//참고치상세 저장
	@RequestMapping("/stnd/jobStrsEvlRefMng/saveRefDetlList.ss")
	public RtnMsg<Map<String, Object>> saveRefDetlList(@RequestBody Map<String, Object> params) throws BizException{
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		jobStrsEvlRefMngService.saveRefDetlList(params);
			
		return rtnMsg;
	}
	
	
	
	
	
	
	
	
}
