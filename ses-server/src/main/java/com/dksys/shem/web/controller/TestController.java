package com.dksys.shem.web.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import com.dksys.shem.api.domain.RtnMsg;
import com.dksys.shem.web.cmon.excel.ExcelConstant;
import com.dksys.shem.web.service.TestService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
public class TestController
{
	@Autowired
	private TestService testService;
	
	@RequestMapping("/test/dbsearch.ab")
	public RtnMsg search()
	{
		log.debug("test/dbsearch debug");
		log.info("test/dbsearch info");
		log.warn("test/dbsearch warn");
		log.error("test/dbsearch error");
		RtnMsg vo = new RtnMsg();
		Map<String, Object> rtnMap = new HashMap<String, Object>();
		
		List<Map<String, String>> result = testService.search();

		log.debug(result.toString());
		
		rtnMap.put("result", result);
		vo.setRtnData(rtnMap);

		return vo;
	}
	
	@RequestMapping("/ses/download/excel")
	public ModelAndView downloadExcel()
	{
		List<Map<String, String>> result = testService.downloadExcel();
		
		return new ModelAndView("excelXlsView", getExcelMap(result));
	}
	
	private Map<String, Object> getExcelMap(List<Map<String, String>> list)
    {
        String [] arrHeader = {"직책코드", "뭐지", "직책명", "상위직책코드", "뎁스", "사용여부", "영문직책명", "임원여부", "팀관리여부"};
        List<String> headerList = Arrays.asList(arrHeader);

        List<List<String>> dataList = new ArrayList<List<String>>();
        List<String> data;
        
        for ( Map<String, String> info : list )
        {	
            data = new ArrayList<String>();
			data.add(info.get("titleCode"));
            data.add(info.get("entCode"));
            data.add(info.get("name"));
            data.add(info.get("parentTitleCode"));
            data.add(String.valueOf(info.get("depth")));
            data.add(info.get("usageState"));
            data.add(info.get("nameEng"));
            data.add(info.get("execYn"));
			data.add(info.get("teamMgrYn"));
            dataList.add(data);
        }

        Map<String, Object> map = new HashMap<>();
        map.put(ExcelConstant.FILE_NAME, "excel");
        map.put(ExcelConstant.HEAD, headerList);
        map.put(ExcelConstant.BODY, dataList);
        return map;
    }
}
