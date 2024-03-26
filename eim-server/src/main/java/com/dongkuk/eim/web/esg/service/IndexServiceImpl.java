package com.dongkuk.eim.web.esg.service;

import com.dongkuk.eim.api.service.RFCService;
import com.dongkuk.eim.exception.BizException;
import lombok.extern.log4j.Log4j2;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Log4j2
@Service
public class IndexServiceImpl implements IndexService {

	@Autowired
	private RFCService rfcService;

	@Resource(name = "sqlSessionTemplate")
	private SqlSessionTemplate dao;

	@Resource(name = "userSqlSessionTemplate")
	private SqlSessionTemplate userDao;
 
	@Override
	public List<Map<String, Object>> getIndexList(Map<String, Object> params) throws BizException {
		return dao.selectList("esg.index.getIndexList", params);
	}

	@Override
	public List<Map<String, Object>> getIndexMonthList(Map<String, Object> params) throws BizException {
		return dao.selectList("esg.index.getIndexMonthList", params);
	}
	
	@Override
	public List<Map<String, Object>> getTotalList(Map<String, Object> params) throws BizException {
		return dao.selectList("esg.index.getTotalList", params);
	} 
	  
	@Override
	public void saveSapDataList(List<Map<String, Object>> param) throws BizException {
		for (int i = 0; i < param.size(); i++) {
			this.insertSapDataList(param.get(i));
		}
	}

	public void insertSapDataList(Map<String, Object> param) throws BizException {

		int cnt = 0;
		int result = 0;

		// 해당 년도 체크
		cnt = dao.selectOne("esg.index.getIndexyearCnt", param);

		if (cnt == 0) {
			result = dao.insert("esg.index.insertSapDataList", param);
		} else {
			result = dao.update("esg.index.updateSapDataList", param);
		}

		if (result == 0) {
			throw new BizException("ECOM999", new String[] { "sap저장을 실패하였습니다." });
		}
	}

	@Override
	public void saveIndexList(Map<String, Object> param) throws BizException {
		List<Map<String, Object>> list = (List<Map<String, Object>>) param.get("indexList");
		for (Map<String, Object> map : list) {
			map.put("USE_YN", "Y");
			switch (String.valueOf(map.get("crud"))) {
			case "C":
				this.dao.insert("esg.index.insertIndex", map);
				break;
			case "U":
				this.dao.update("esg.index.updateIndex", map);
				break;
			}
		}
	}

	@Override
	public List<Map<String, Object>> getIndexYears(Map<String, Object> params) throws BizException {
		return dao.selectList("esg.index.getIndexYears", params);
	}
	
	@Override
	public List<Map<String, Object>> getDataSheetIndexYears(Map<String, Object> params) throws BizException {
		return dao.selectList("esg.index.getDataSheetIndexYears", params);
	};   
	 
  
	//월별인덱스 데이터
	@Override
	public List<Map<String, Object>> getIndexMonths(Map<String, Object> params) throws BizException {
		return dao.selectList("esg.index.getIndexMonths", params);
	}
	 

	@Override
	public void saveIndexData(List<Map<String, Object>> list, List<String> years) throws BizException {
		for (Map<String, Object> map : list) {
			
			int indexSeq =  (int) map.get("indexSeq");
			String registerType= this.dao.selectOne("esg.index.getRegisterType", indexSeq);
			
			
			if(registerType.equals("M")) {
				

				Map<String, Object> monthMap = new HashMap<>();
				monthMap.put("indexSeq", map.get("indexSeq"));
				monthMap.put("userId", map.get("userId"));
				
				this.dao.delete("esg.index.deleteMonthData", indexSeq);
			}
			
			
			dao.update("esg.index.updateIndexForIndexData", map);

			if (map.get("fileSeq") != null) {
				String fileCrud = (String) map.get("fileCrud");
				if (!"R".equals(fileCrud)) {
					Map<String, Object> p = new HashMap<>();
					p.put("fileSeq", map.get("fileSeq"));
					p.put("userId", map.get("userId"));

					if ("C".equals(fileCrud) || "U".equals(fileCrud)) {
						// 신규/수정 파일 사용 처리
						p.put("useYn", "Y");
						p.put("delYn", "N");
					} else if ("D".equals(fileCrud)) {
						// 기존 파일 삭제 처리
						p.put("useYn", "N");
						p.put("delYn", "Y");
					}
					this.dao.update("common.file.updateFile", p);
				}
			}

			for (String year : years) {
				Map<String, Object> yearMap = new HashMap<>();
				yearMap.put("indexSeq", map.get("indexSeq"));
				yearMap.put("year", year);
				yearMap.put("dataText", map.get("data_" + year));
				yearMap.put("userId", map.get("userId"));
				dao.update("esg.index.saveIndexYear", yearMap);
			}
		}
	}

	
	
	@Override
	public  Map<String, Object> saveUploadIndexData(List<Map<String, Object>> list, String year, String registerFormSeq, int fileSeq, String userId)throws BizException {
		 
		int success = 0;
		//최종 저장시 파일사용 여부 y
		Map<String, Object> p = new HashMap<>();
		p.put("fileSeq", fileSeq);
		p.put("useYn", "Y");
		p.put("delYn", "N");
		p.put("userId", userId);

		success =dao.update("common.file.updateFile", p);
		
		Map<String, Object> result = new HashMap<>();
		 
	    List<Map<String, Object>> insertList =  new ArrayList<>(Arrays.asList());
 		 
		if(success > 0) {
			if(registerFormSeq.equals("M")) {
				
				for (Map<String, Object> map : list) {
					
					//데이터 타입 따로 업데이트
					Map<String, Object> typeMap = new HashMap<>();
					
					typeMap.put("indexSeq", map.get("indexSeq"));
					typeMap.put("dataType", map.get("dataType"));
					typeMap.put("userId", userId);
					this.dao.update("esg.index.updateDataTypeData", typeMap);
					
					
					for(int i = 1; i < 13; i++) {
						
						
						//월별
						Map<String, Object> monthMap = new HashMap<>();
						monthMap.put("indexSeq", map.get("indexSeq"));
						monthMap.put("userId", userId);
						monthMap.put("year", year);
						monthMap.put("dataType", map.get("dataType"));
						 			
					  
	 					monthMap.put("month", i);
	 					monthMap.put("dataText", map.get("month"+i));
	 					
	 					
						/*if(i == 1) {						 
							monthMap.put("dataText", map.get("jan"));
						}else if(i == 2){
							monthMap.put("dataText", map.get("fab"));
						}else if(i == 3){
							monthMap.put("dataText", map.get("mas"));
						}else if(i == 4){
							monthMap.put("dataText", map.get("apr"));
						}else if(i == 5){
							monthMap.put("dataText", map.get("may"));
						}else if(i == 6){
							monthMap.put("dataText", map.get("jun"));
						}else if(i == 7){
							monthMap.put("dataText", map.get("jul"));
						}else if(i == 8){
							monthMap.put("dataText", map.get("aug"));
						}else if(i == 9){
							monthMap.put("dataText", map.get("sep"));
						}else if(i == 10){
							monthMap.put("dataText", map.get("oct"));
						}else if(i == 11){
							monthMap.put("dataText", map.get("nov"));
						}else if(i == 12){
							monthMap.put("dataText", map.get("dec"));
						}*/
						
						insertList.add(monthMap);
 					}
					
					
					
 					 
				}
				 
				
				
			}else {
				for (Map<String, Object> map : list) {
					
					//데이터 타입 따로 업데이트
					Map<String, Object> typeMap = new HashMap<>();
					
					typeMap.put("indexSeq", map.get("indexSeq"));
					typeMap.put("dataType", map.get("dataType"));
					typeMap.put("userId", userId);
					this.dao.update("esg.index.updateDataTypeData", typeMap);
				 	
					//연도별
					Map<String, Object> yearMap = new HashMap<>();
			 
					yearMap.put("indexSeq", map.get("indexSeq"));
					yearMap.put("year", year);
					yearMap.put("userId",userId);
					yearMap.put("dataText", map.get("dataText"));
	 				
					
 					insertList.add(yearMap);
					

 					
					
					
				}
			}
			
			
			 
			
	        Map<String, Object> params = new HashMap<String, Object>();
 			
	        params.put("list", insertList);
	        //this.dao.update("esg.index.saveMonthData", insertList);
	        
			  
			if(registerFormSeq.equals("M")) {
				this.dao.update("esg.index.saveMonthDataList", params);
				
			}else {
				this.dao.update("esg.index.saveIndexYearList", params);
			}

			 
		
		}else { 
			
			result.put("result", "실패- 저장할 파일을 확인하길 바랍니다.");
			return result;
			
			
		}
		
		result.put("result", "성공");
		return result;
		
		 
	}
	
	
	// 인덱스별 데이터 관리 > 월별 데이터 가져오기.sujeong
	@Override
	public List<Map<String, Object>> getMonthDataList(Map<String, Object> param) throws BizException {
		return dao.selectList("esg.index.getMonthDataList", param);
	};

	// 인덱스별 데이터 관리 > 월별 저장.sujeong
	@Override 
	public void saveIndexMonthData(List<Map<String, Object>> list) throws BizException {
		
	 
		
		
		for (var i = 0; i < list.size(); i++) {
			int indexSeq = (int) list.get(i).get("indexSeq");
			String registerType= this.dao.selectOne("esg.index.getRegisterType", indexSeq);
			
			Map<String, Object> monthMap = new HashMap<>();
			
			monthMap.put("indexSeq", list.get(i).get("indexSeq"));
			monthMap.put("userId", list.get(i).get("userId"));
			monthMap.put("dataType", list.get(i).get("dataType"));
			
 			//월별 저장시 연도별 데이터 삭제처리
			if(registerType.equals("Y")) {	
				this.dao.update("esg.index.updateIndexDataForMonthData",monthMap);
				this.dao.update("esg.index.updateYearDataForMonthData", monthMap);
				
			} 
		
			List monthDataList = (List) list.get(i).get("monthDataList");
 
			for (var j = 0; j < monthDataList.size(); j++) {

				int monthIntData = 0;
				String monthStringData = "";

				//Map<String, Object> monthMap = new HashMap<>();

				if (list.get(i).get("dataType").equals("NUM")) {

					if (monthDataList.get(j) == null) {
						monthIntData = 0;
					} else {
						monthIntData = (int) monthDataList.get(j);
					}

					monthMap.put("dataText", monthIntData);
					monthMap.put("month", j + 1);
					//monthMap.put("indexSeq", list.get(i).get("indexSeq"));
					monthMap.put("crud", list.get(i).get("crud"));
					monthMap.put("year", list.get(i).get("year"));
					//monthMap.put("userId", list.get(i).get("userId"));
					//monthMap.put("dataType", list.get(i).get("dataType"));
					this.dao.update("esg.index.saveIndexMonth", monthMap);

				} else {

					if (monthDataList.get(j) == null) {
						monthStringData = null;
					} else {
						monthStringData = (String) monthDataList.get(j);
					}
					monthMap.put("dataText", monthStringData);

					monthMap.put("month", j + 1);
					//monthMap.put("indexSeq", list.get(i).get("indexSeq"));
					monthMap.put("crud", list.get(i).get("crud"));
					monthMap.put("year", list.get(i).get("year"));
					//monthMap.put("userId", list.get(i).get("userId"));
					//monthMap.put("dataType", list.get(i).get("dataType"));
					this.dao.update("esg.index.saveIndexMonth", monthMap);

				}

			}
		}

	}

	@Override
	public String getManagerIdByUserId(Map<String, Object> params) throws BizException {
		return this.userDao.selectOne("user.getManagerIdByUserId", params);
	}

	@Override
	public void saveApprovalData(List<String> years, List<Map<String, Object>> approvalList) throws BizException {
		for (Map<String, Object> map : approvalList) {
			// 인덱스 데이터 생성
			map.put("approvalYn", "N");
			map.put("useYn", "N");
			this.dao.insert("esg.index.insertIndex", map);
			int newIndexSeq = (int) map.get("newIndexSeq");

			// 연도별 데이터 복사(사용하지 않는 년도 데이터도 복사하기 위함)
			this.dao.insert("esg.index.copyIndexYear", map);

			// 파일 복사
			if (map.get("fileSeq") != null) {
				String fileCrud = (String) map.get("fileCrud");
				if ("C".equals(fileCrud) || "R".equals(fileCrud) || "U".equals(fileCrud)) {
					Map<String, Object> p = new HashMap<>();
					p.put("fileSeq", map.get("fileSeq"));
					p.put("fileGroupKey", newIndexSeq);
					p.put("userId", map.get("userId"));
					p.put("useYn", "Y");
					p.put("delYn", "N");
					this.dao.insert("common.file.copyFile", p);
				}
			}

			// 연도별 데이터 merge
			for (String year : years) {
				Map<String, Object> yearMap = new HashMap<>();
				yearMap.put("indexSeq", newIndexSeq);
				yearMap.put("year", year);
				yearMap.put("dataText", map.get("data_" + year));
				yearMap.put("userId", map.get("userId"));
				this.dao.update("esg.index.saveIndexYear", yearMap);
			}
		}
	}

	@Override
	public void completeApprovalData(Map<String, Object> param) throws BizException {
		// 기존 인덱스 비사용 처리
		this.dao.update("esg.index.updateIndexsUseYn", param);
		// 새 인덱스 승인 처리
		this.dao.update("esg.index.updateIndexsApprovalYn", param);
	}

	@Override
	public List<Map<String, Object>> getSapinfoData(Map<String, Object> param) throws BizException {
		// 인사 정보 리스트
		List<Map<String, Object>> resultTable = null;
		resultTable = rfcService.getSapinfoData(param);
		return resultTable;
	}
	
	// 인덱스별 데이터 관리 > 수식가능한 데이터 리스트.sujeong
	@Override
	public List<Map<String, Object>> getCalculationDataList(Map<String, Object> param) throws BizException{
		return dao.selectList("esg.index.getCalculationDataList", param);
	};
    
	
	// 인덱스별 데이터 관리 > 수식가능한 데이터 리스트.sujeong
	@Override
	public List<Map<String, Object>> getSingleDataList(Map<String, Object> param) throws BizException{
		return dao.selectList("esg.index.getSingleDataList", param);
	};
    
	

	@Override
	public List<Map<String, Object>> getFormSheetIndexYear(Map<String, Object> params) throws BizException {
		return dao.selectList("esg.index.getFormSheetIndexYear", params);
	};   
	
	@Override
	public List<Map<String, Object>> getFormIndexMonths(Map<String, Object> params) throws BizException {
		return dao.selectList("esg.index.getFormIndexMonths", params);
	}
	

    // 데이터열람 권한관리 저장
    @Override
	public void saveViewIndexList(Map<String, Object> param) throws BizException {   	
    	List<Map<String, Object>> list = (List<Map<String, Object>>) param.get("indexList");
		for (Map<String, Object> map : list) {
			this.dao.update("esg.index.updateViewIndex", map);
		}  
	}
    
    
    //원본 데이터
    @Override
	public List<Map<String, Object>> getOriginalDataList(Map<String, Object> params) throws BizException{
    	List<Map<String, Object>> list = null; 	
    	if(params.get("registerFormSeq").equals("Y")) {
    		list = dao.selectList("esg.index.getOriginalDataYearList", params);
    	}else {
    		list = dao.selectList("esg.index.getOriginalDataMonthList", params);
    	}
		return list;
	}
    
    
 
    //파일 업로드한 데이터
    @Override
	public List<Map<String, Object>> getUploadDataList(Map<String, Object> params) throws BizException{
    	List<Map<String, Object>> list = null; 	
   
    	
    	
    	if(params.get("registerFormSeq").equals("Y")) {
    		list = dao.selectList("esg.index.getUploadDataYearList", params);
    	}else {
    		list = dao.selectList("esg.index.getUploadDataMonthList", params);
    	}
		return list;
 	}

    
    
    

}
