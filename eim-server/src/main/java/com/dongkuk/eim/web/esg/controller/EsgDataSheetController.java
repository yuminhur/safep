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

    @RequestMapping("/api/public/getDataSheetInfo.eim")
    public RtnMsg<Map<String, Object>> getDataSheetInfo(@RequestBody Map<String, Object> params) throws BizException {
        Map<String, Object> paramMap = new HashMap<>();

        paramMap.put("announceYn", "Y");
        paramMap.put("useYn", "Y");
        List<Map<String, Object>> years = yearService.getYears(paramMap);

        paramMap = new HashMap<>();
        paramMap.put("useYn", "Y");
        paramMap.put("delYn", "N");
        List<Map<String, Object>> categories = categoryService.getCategories(paramMap);

        paramMap = new HashMap<>();
        paramMap.put("parentCodeId", "UNIT");
        List<Map<String, Object>> unitCodes = commonCodeService.getCodeList(paramMap);

        paramMap = new HashMap<>();
        paramMap.put("useYn", "Y");
        paramMap.put("delYn", "N");
        List<Map<String, Object>> indexList = indexService.getIndexList(paramMap);

        paramMap = new HashMap<>();
        List<Integer> paramIndexSeq = indexList.stream().map(m -> Integer.valueOf(m.get("indexSeq").toString())).collect(Collectors.toList());
        List<String> paramYears = years.stream().map(m -> (String) m.get("year")).collect(Collectors.toList());
        paramMap.put("indexSeqs", paramIndexSeq);
        paramMap.put("years", paramYears);
        List<Map<String, Object>> indexYears = indexService.getIndexYears(paramMap);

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

        RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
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
    
     
    
    //sap 데이터 저장(인사)
    @RequestMapping("/api/public/saveSapDataList.eim")
    public RtnMsg<Map<String, Object>> saveSapDataList(@RequestBody List<Map<String, Object>> params) throws BizException {
     
    	indexService.saveSapDataList(params);
		return new RtnMsg<>();
    
    }
    
    
    
    
    

}
