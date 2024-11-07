package com.dongkuk.eim.web.esg.controller;

import com.dongkuk.eim.api.domain.RtnMsg;
import com.dongkuk.eim.exception.BizException;
import com.dongkuk.eim.web.common.service.FileService;
import com.dongkuk.eim.web.esg.service.CategoryService;
import com.dongkuk.eim.web.esg.service.IndexService;
import com.dongkuk.eim.web.esg.service.YearService;
import com.dongkuk.eim.web.stnd.service.CommonCodeService;
import com.dongkuk.eim.web.stnd.service.UserRoleMngService;
import lombok.extern.log4j.Log4j2;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * ESG Data Sheet (공시 화면)
 */
@Log4j2
@RestController
@RequestMapping("/esg")
public class EsgDataSheetController {

	@Autowired
	private YearService yearService;

	@Autowired
	private CategoryService categoryService;

	@Autowired
	private IndexService indexService;

	@Autowired
	private CommonCodeService commonCodeService;

	@Autowired
	private FileService fileService;

	@Autowired
	private UserRoleMngService userRoleMngService;

	// 인덱스별 데이터 관리 > 월별 데이터 가져오기 
	@RequestMapping("/api/public/getMonthDataList.eim")
	public RtnMsg<Map<String, Object>> getMonthDataList(@RequestBody Map<String, Object> param) throws BizException {

		Map<String, Object> rtnMap = new HashMap<>();
		List<Map<String, Object>> list = indexService.getMonthDataList(param);
		rtnMap.put("list", list);
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		rtnMsg.setRtnData(rtnMap);
		return rtnMsg;
	}
	 
	
	// 인덱스 > 목록 조회
	@RequestMapping("/api/public/getFormSheetInfo.eim")
	public RtnMsg<Map<String, Object>> getIndexList(@RequestBody Map<String, Object> param) throws BizException {
		 
		Map<String, Object> rtnMap = new HashMap<>();
		 
		param.put("announceYn", "Y");
		param.put("useYn", "Y");
 		List<Map<String, Object>> years = yearService.getYears(param);
	
 		//인덱스 데이터 리스트
		List<Map<String, Object>> indexList  = null;
		
		indexList = indexService.getIndexList(param);
		 
		
		//연도별 인덱스 데이터
		List<Map<String, Object>> indexYears = null;
		
		//월별 인덱스 데이터- 사용안함
		//List<Map<String, Object>> indexMonths = null;
		
 
		//연도인 경우 
		List<Integer> paramIndexSeq = indexList.stream().map(m -> Integer.valueOf(m.get("indexSeq").toString()))
				.collect(Collectors.toList());	 
 		param.put("indexSeqs", paramIndexSeq);
 		
 		indexYears = indexService.getFormSheetIndexYear(param);	
 
 
		//rtnMap.put("indexMonths", indexMonths); 	
		rtnMap.put("indexYears", indexYears);
		//rtnMap.put("years", years);
		//rtnMap.put("indexList", indexList);


		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		rtnMsg.setRtnData(rtnMap);
		return rtnMsg;
	}
	
	
	

	@RequestMapping("/api/public/getDataSheetInfo.eim")
	public RtnMsg<Map<String, Object>> getDataSheetInfo(@RequestBody Map<String, Object> params) throws BizException {
		Map<String, Object> paramMap = new HashMap<>();

		paramMap.put("announceYn", "Y");
		paramMap.put("useYn", "Y");
		paramMap.put("comOrgId", params.get("comOrgId"));
		List<Map<String, Object>> years = yearService.getYears(paramMap);

		paramMap = new HashMap<>();
		paramMap.put("useYn", "Y");
		paramMap.put("delYn", "N");  
		paramMap.put("comOrgId", params.get("comOrgId"));
		List<Map<String, Object>> categories = categoryService.getCategories(paramMap);

		paramMap = new HashMap<>();
		paramMap.put("parentCodeId", "UNIT");
		List<Map<String, Object>> unitCodes = commonCodeService.getCodeList(paramMap);

		paramMap = new HashMap<>();
		paramMap.put("useYn", "Y");
		paramMap.put("delYn", "N");
		paramMap.put("comOrgId", params.get("comOrgId"));
		
 		paramMap.put("orgId", params.get("orgId"));
		List<Map<String, Object>> indexList = indexService.getIndexList(paramMap);
		List<Map<String, Object>> authList = userRoleMngService.getAuthList(paramMap);
		

		paramMap = new HashMap<>();
		List<Integer> paramIndexSeq = indexList.stream().map(m -> Integer.valueOf(m.get("indexSeq").toString()))
				.collect(Collectors.toList());
		List<String> paramYears = years.stream().map(m -> (String) m.get("year")).collect(Collectors.toList());
		paramMap.put("indexSeqs", paramIndexSeq);
		paramMap.put("years", paramYears);
		paramMap.put("comOrgId", params.get("comOrgId"));	
		List<Map<String, Object>> indexYears =null;

		if(params.get("url") != null) {
			indexYears = indexService.getDataSheetIndexYears(paramMap);
		}else {
			indexYears = indexService.getIndexYears(paramMap);
		}
	 
		paramMap.put("indexSeqs", paramIndexSeq);
		paramMap.put("years", paramYears);

		paramMap.put("comOrgId", params.get("comOrgId"));

		List<Map<String, Object>> totalList = indexService.getTotalList(paramMap);
		
		// 월별인덱스 데이터
		paramMap = new HashMap<>();
		List<Integer> paramIndexForMonthDataSeq = indexList.stream()
				.map(m -> Integer.valueOf(m.get("indexSeq").toString())).collect(Collectors.toList());
		List<String> paramYearsForMonthData = years.stream().map(m -> (String) m.get("year"))
				.collect(Collectors.toList());
		paramMap.put("indexSeqs", paramIndexForMonthDataSeq);
		paramMap.put("years", paramYearsForMonthData);

		paramMap.put("comOrgId", params.get("comOrgId"));
		List<Map<String, Object>> indexMonths = indexService.getIndexMonths(paramMap);

		paramMap = new HashMap<>();
		paramMap.put("fileGroupCodeCd", "ESG_INDEX");
		paramMap.put("useYn", "Y");
		paramMap.put("delYn", "N");
		List<Map<String, Object>> files = fileService.getFiles(paramMap);

		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("years", years);
		rtnMap.put("categories", categories);
		rtnMap.put("indexList", indexList);
		rtnMap.put("indexYears", indexYears);
		rtnMap.put("unitCodes", unitCodes);
		rtnMap.put("files", files);
		rtnMap.put("indexMonths", indexMonths);
		rtnMap.put("totalList", totalList);
		rtnMap.put("authList", authList);
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		rtnMsg.setRtnData(rtnMap);
		return rtnMsg;
	}

	// EIM Guide 화면 >  지주사.회사 코드 조회
	@GetMapping("/api/public/getIsComOrgId.eim")
	public RtnMsg<Map<String, Object>> getIsComOrgId(@RequestParam String encUserId) throws BizException {
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();

		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("comOrgId", userRoleMngService.getIsComOrgId(encUserId));

		rtnMsg.setRtnData(rtnMap);
		return rtnMsg;
	}

	// EIM Guide 화면 > 관리자 여부 판별
	@GetMapping("/api/public/getIsAdmin.eim")
	public RtnMsg<Map<String, Object>> getDataSheetInfo(@RequestParam String encUserId) throws BizException {
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();

		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("isAdmin", userRoleMngService.getIsAdmin(encUserId));

		rtnMsg.setRtnData(rtnMap);
		return rtnMsg;
	}

	@RequestMapping("/api/public/getHrdIndexList.eim")
	public RtnMsg<Map<String, Object>> getHrdIndexList(@RequestBody Map<String, Object> params) throws BizException {
		Map<String, Object> paramMap = new HashMap<>();

		paramMap = new HashMap<>();
		paramMap.put("useYn", "Y");
		paramMap.put("delYn", "N");

		List<Map<String, Object>> indexList = indexService.getIndexList(paramMap);

		Map<String, Object> rtnMap = new HashMap<>();

		rtnMap.put("indexList", indexList);

		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		rtnMsg.setRtnData(rtnMap);
		return rtnMsg;
	}

	// sap 데이터 저장(인사)
	@RequestMapping("/api/public/saveSapDataList.eim")
	public RtnMsg<Map<String, Object>> saveSapDataList(@RequestBody List<Map<String, Object>> params)
			throws BizException {

		indexService.saveSapDataList(params);
		return new RtnMsg<>();

	}
	
	
	   
    @RequestMapping("/getCheckUploadData.eim")
    public RtnMsg<Map<String, Object>> getCheckUploadData(@RequestBody Map<String, Object> param) throws BizException, InvalidFormatException {

    	 
		Map<String, Object> rtnMap = new HashMap<>();
		//원본 데이터
		// dataUploadType 수정일경우 현재년도 데이테, 신규일 경우 전년도 데이터
		List<Map<String, Object>> originalDataList = indexService.getOriginalDataList(param);
		
		//파일 업로드한 데이터
		List<Map<String, Object>> uploadDataList = indexService.getUploadDataList(param);
		
		//파일 업로드한 데이터 및 원본데이터 전체
		List<Map<String, Object>> uploadDataListALL = indexService.getUploadDataListALL(param);
		
		
		rtnMap.put("originalDataList", originalDataList);

		rtnMap.put("uploadDataList", uploadDataList);
		
		rtnMap.put("uploadDataListALL", uploadDataListALL);
		
		
		
		
		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		rtnMsg.setRtnData(rtnMap);
		return rtnMsg;
    }
    
    

}
