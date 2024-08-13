package com.dongkuk.eim.web.esg.service;

import com.dongkuk.eim.api.service.RFCService;
import com.dongkuk.eim.exception.BizException;
import lombok.extern.log4j.Log4j2;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import java.lang.reflect.Array;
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

	/*
	 * @Override public List<Map<String, Object>> getIndexMonthList(Map<String,
	 * Object> params) throws BizException { return
	 * dao.selectList("esg.index.getIndexMonthList", params); }
	 */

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

	// 월별인덱스 데이터
	@Override
	public List<Map<String, Object>> getIndexMonths(Map<String, Object> params) throws BizException {
		return dao.selectList("esg.index.getIndexMonths", params);
	}

	@Override
	public void saveIndexData(List<Map<String, Object>> list, List<String> years) throws BizException {
		for (Map<String, Object> map : list) {

			int indexSeq = (int) map.get("indexSeq");
			String registerType = this.dao.selectOne("esg.index.getRegisterType", indexSeq);

			if (registerType.equals("M")) {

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
	public Map<String, Object> saveUploadIndexData(List<Map<String, Object>> list, String year, String registerFormSeq,
			int fileSeq, String userId) throws BizException {

		int success = 0;
		// 최종 저장시 파일사용 여부 y
		Map<String, Object> p = new HashMap<>();
		p.put("fileSeq", fileSeq);
		p.put("useYn", "Y");
		p.put("delYn", "N");
		p.put("userId", userId);

		success = dao.update("common.file.updateFile", p);

		Map<String, Object> result = new HashMap<>();

		List<Map<String, Object>> insertList = new ArrayList<>(Arrays.asList());

		if (success > 0) {
		 
			for (Map<String, Object> map : list) {

				// 데이터 타입 따로 업데이트
				Map<String, Object> typeMap = new HashMap<>();

				typeMap.put("indexSeq", map.get("indexSeq"));
				typeMap.put("dataType", map.get("dataType"));
				
				//현재 연도별만 저장
				typeMap.put("registerType","Y");
				typeMap.put("userId", userId);
				this.dao.update("esg.index.updateDataTypeData", typeMap);

				// 연도별
				Map<String, Object> yearMap = new HashMap<>();

				yearMap.put("indexSeq", map.get("indexSeq"));
				yearMap.put("year", year);
				yearMap.put("userId", userId);
				yearMap.put("dataText", String.valueOf( map.get("dataText")));    

				insertList.add(yearMap);

			}
		 

			Map<String, Object> params = new HashMap<String, Object>();

			params.put("list", insertList);

			this.dao.update("esg.index.saveIndexYearList", params);

		} else {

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
			String registerType = this.dao.selectOne("esg.index.getRegisterType", indexSeq);

			Map<String, Object> monthMap = new HashMap<>();

			monthMap.put("indexSeq", list.get(i).get("indexSeq"));
			monthMap.put("userId", list.get(i).get("userId"));
			monthMap.put("dataType", list.get(i).get("dataType"));

			// 월별 저장시 연도별 데이터 삭제처리
			if (registerType.equals("Y")) {
				this.dao.update("esg.index.updateIndexDataForMonthData", monthMap);
				this.dao.update("esg.index.updateYearDataForMonthData", monthMap);

			}

			List monthDataList = (List) list.get(i).get("monthDataList");

			for (var j = 0; j < monthDataList.size(); j++) {

				int monthIntData = 0;
				String monthStringData = "";

				// Map<String, Object> monthMap = new HashMap<>();

				if (list.get(i).get("dataType").equals("NUM")) {

					if (monthDataList.get(j) == null) {
						monthIntData = 0;
					} else {
						monthIntData = (int) monthDataList.get(j);
					}

					monthMap.put("dataText", monthIntData);
					monthMap.put("month", j + 1);
					// monthMap.put("indexSeq", list.get(i).get("indexSeq"));
					monthMap.put("crud", list.get(i).get("crud"));
					monthMap.put("year", list.get(i).get("year"));
					// monthMap.put("userId", list.get(i).get("userId"));
					// monthMap.put("dataType", list.get(i).get("dataType"));
					this.dao.update("esg.index.saveIndexMonth", monthMap);

				} else {

					if (monthDataList.get(j) == null) {
						monthStringData = null;
					} else {
						monthStringData = (String) monthDataList.get(j);
					}
					monthMap.put("dataText", monthStringData);

					monthMap.put("month", j + 1);
					// monthMap.put("indexSeq", list.get(i).get("indexSeq"));
					monthMap.put("crud", list.get(i).get("crud"));
					monthMap.put("year", list.get(i).get("year"));
					// monthMap.put("userId", list.get(i).get("userId"));
					// monthMap.put("dataType", list.get(i).get("dataType"));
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

	// 인덱스별 데이터 관리 > 수식가능한 데이터 리스트
	@Override
	public List<Map<String, Object>> getCalculationDataList(Map<String, Object> param) throws BizException {
		
		
		List<Map<String, Object>> list =  dao.selectList("esg.index.getCalculationDataList", param);
		
		List<Map<String, Object>> calculationDataList = null;
		int success = 0;
		
		if(list.size() == 0) {
			success = dao.insert("esg.index.insertAddDataList", param);
			success += dao.insert("esg.index.insertDivideDataList", param);
			success += dao.insert("esg.index.insertEqualDataList", param);
			success += dao.insert("esg.index.insertMultiAddDataList", param);
			
			System.out.print("success=="+success);
			if(success > 0 ) {
				calculationDataList =  dao.selectList("esg.index.getCalculationDataList", param);
			}else {
				calculationDataList = null;
			}
			
		}else {
			calculationDataList = list;
		}
		
		return calculationDataList;
	};
	
	@Override
	public List<Map<String, Object>> calculateAddData(String year,Integer keyIssueSeq, List<Map<String, Object>> calculateList) throws BizException{
		
		Map<String, Object> params = new HashMap<String, Object>();
		
		for (Map<String, Object> map : calculateList) {
			
			String indexNm = (String) map.get("indexNm");
			int indexSeq = (int) map.get("indexSeq");
			
			String calType = (String) map.get("calType");
			//플러스인 경우만 
			String [] indexArray = indexNm.split(":");
			 
			Map<String, Object> param = new HashMap<String, Object>();
			String addIndexNm = indexArray[0];
			
 			param.put("addIndexNm", addIndexNm);
			param.put("indexSeq", indexSeq);
			param.put("year", year);
			
			
			 
			//예외처리(M 또는 E인 경우) 쿼리 7개 원부자재 사용량, /재생 원부자재 사용량/ 총 취수량 / 폐기물 처리량/, 처분량/, 에너지 총 사용량/, 온실가스 배출량 (Scope 1 & Scope 2)
			String areaNm = indexArray[1];
			areaNm =areaNm.replaceAll(" ",  "");
			 
			String multiIndexNm = addIndexNm.replaceAll(" ",  "");
			 
			param.put("multiIndexNm", multiIndexNm);
			param.put("areaNm", areaNm);
			
			
			//기타인 경우 키이슈명에 따라 합계가 다름 수자원- 6	폐기물(부산물) -7 기타 
			int keyIssueSeqForIndex = (int) map.get("keyIssueSeq");
			param.put("keyIssueSeqForIndex", keyIssueSeqForIndex);
			
						 
			if(calType.equals("M")) {
				this.dao.update("esg.index.updateMultiAddData", param);
				
			}else if(calType.equals("A")) {
				this.dao.update("esg.index.updateAddData", param);
				
			}else if(calType.equals("E")) {
				
				if(multiIndexNm.equals("공정용수사용량")) {
					param.put("equalIndexNm", "공업용수");
				}else {
					param.put("equalIndexNm", null);
				}
				this.dao.update("esg.index.updateEqualData", param);
				
			}
			 
		}
		
		params.put("year", year);
		params.put("keyIssueSeq", keyIssueSeq);
		
		
		//calculateDivideData( year, keyIssueSeq,  calculateList);
		 
		 
		
		return dao.selectList("esg.index.getCalculationDataList", params);
		
	};

	
	@Override
	public List<Map<String, Object>> calculateDivideData(String year,Integer keyIssueSeq, List<Map<String, Object>> calculateList) throws BizException{
	    
		Map<String, Object> params = new HashMap<String, Object>();
		
		
		for (Map<String, Object> map : calculateList) {
			
			String indexNm = (String) map.get("indexNm");
			int indexSeq = (int) map.get("indexSeq");
			int mapKeyIssueSeq = (int) map.get("keyIssueSeq");
			
			String calType = (String) map.get("calType");
			
 			//플러스인 경우만 
			String [] indexArray = indexNm.split(":");
			
			Map<String, Object> param = new HashMap<String, Object>();
			String firstIndexNm = indexArray[0];
			
 			param.put("indexSeq", indexSeq);
			param.put("year", year);
			
			
			//예외처리 쿼리 7개 원부자재 사용량, /재생 원부자재 사용량/ 총 취수량 / 폐기물 처리량/, 처분량/, 에너지 총 사용량/, 온실가스 배출량 (Scope 1 & Scope 2)
			String areaNm = indexArray[1];			
			areaNm =areaNm.replaceAll(" ",  "");
 			
			String divideIndexNm = firstIndexNm.replaceAll(" ",  "");

			param.put("firstIndexNm", divideIndexNm);
			param.put("secondIndexNm", divideIndexNm);
			param.put("keyIssueSeq", mapKeyIssueSeq);
			param.put("areaNm", areaNm);
			
			 
			if(calType.equals("D")) {
				this.dao.update("esg.index.calculateDivideData", param);	
			}
		}
		
	 
		params.put("year", year);
		params.put("keyIssueSeq", keyIssueSeq);
		
		return dao.selectList("esg.index.getCalculationDataList", params);
		
	};
	
	
	@Override
	public List<Map<String, Object>> saveCalculateData(String year,String userId, List<Map<String, Object>> calculateList) throws BizException{
		
 
		List<Integer> indexSeqs = new ArrayList<>(Arrays.asList());

        List<Map<String, Object>> list = new ArrayList<>();
    	
        Map<String, Object> result = new HashMap<>();
        
        Map<String, Object> params = new HashMap<String, Object>();
        
        
        
		for (Map<String, Object> map : calculateList) {
			
			Map<String, Object> param = new HashMap<String, Object>();

			int indexSeq= (int)map.get("indexSeq");
			
			
 			indexSeqs.add(indexSeq);
			
			param.put("dataText", map.get("dataText"));
			param.put("indexSeq",indexSeq);
			param.put("year", year);
			param.put("userId", userId);
			
			
			int success = this.dao.update("esg.index.updateCalculateData", param);
			
			//월별등록을 연도 등록으로 변환 
			this.dao.update("esg.index.updateRegisterType", param);
			
			if(success <= 0 ) {
				log.error("데이터 저장 중 오류가 발생하였습니다.", "데이터 빈값");
 	            result.put("result", "failure");
 				result.put("message", "null");
 				list.add(result);
 				return list;
 				
			}			
		}

		
		params.put("year", year);
		params.put("indexSeqs", indexSeqs);
		
		result.put("result", "success");
		result.put("resultDataList", dao.selectList("esg.index.getResultDataList", params));
		
		list.add(result);
		
 		return list;
		
	};
	    
	 
	 
	
	
	// 인덱스별 데이터 관리 > 수식가능한 데이터 리스트.sujeong
	@Override
	public List<Map<String, Object>> getSingleDataList(Map<String, Object> param) throws BizException {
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

	// 원본 데이터
	@Override
	public List<Map<String, Object>> getOriginalDataList(Map<String, Object> params) throws BizException {
		List<Map<String, Object>> list = null;

		list = dao.selectList("esg.index.getOriginalDataYearList", params);
		return list;
	}

	// 파일 업로드한 데이터
	@Override
	public List<Map<String, Object>> getUploadDataList(Map<String, Object> params) throws BizException {
		List<Map<String, Object>> list = null;
		list = dao.selectList("esg.index.getUploadDataYearList", params);

		return list;
	}
	
	// 원본과 새파일 데이터
	@Override
	public List<Map<String, Object>> getUploadDataListALL(Map<String, Object> params) throws BizException {
		List<Map<String, Object>> list = null;
		list = dao.selectList("esg.index.getUploadDataYearListALL", params);

		return list;
	}

	@Override
	public List<Map<String, Object>> getCalculationSingleDataList(Map<String, Object> param) throws BizException {
		return dao.selectList("esg.index.getCalculationSingleDataList", param);
	};

}
