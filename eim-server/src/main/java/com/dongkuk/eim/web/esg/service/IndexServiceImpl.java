package com.dongkuk.eim.web.esg.service;

import com.dongkuk.eim.exception.BizException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class IndexServiceImpl implements IndexService {

	private final Logger log = LogManager.getLogger(this.getClass());

	@Resource(name = "sqlSessionTemplate")
	private SqlSessionTemplate dao;

	@Override
	public List<Map<String, Object>> getIndexList(Map<String, Object> params) throws BizException {
		return dao.selectList("esg.index.getIndexList", params);
	}

	@Override
	public void saveIndexList(Map<String, Object> param) throws BizException {
		List<Map<String, Object>> list = (List<Map<String, Object>>) param.get("indexList");
		for (Map<String, Object> map : list) {
			switch (String.valueOf(map.get("crud"))) {
				case "C":
					dao.selectList("esg.index.insertIndex", map);
					break;
				case "U":
					dao.selectList("esg.index.updateIndex", map);
					break;
			}
		}
	}

	@Override
	public List<Map<String, Object>> getIndexYears(Map<String, Object> params) throws BizException {
		return dao.selectList("esg.index.getIndexYears", params);
	}

	@Override
	public void saveIndexData(List<Map<String, Object>> list, List<String> years) throws BizException {
		for (Map<String, Object> map : list) {
			dao.update("esg.index.updateIndexForIndexData", map);

			String fileCrud = (String) map.get("fileCrud");
			// 기존 파일 삭제 처리
			if ("U".equals(fileCrud) || "D".equals(fileCrud)) {
				Map<String, Object> p = new HashMap<>();
				p.put("useYn", "N");
				p.put("delYn", "Y");
				p.put("fileGroupCodeCd", "ESG_INDEX");
				p.put("fileGroupKey", map.get("indexSeq"));
				p.put("userId", map.get("userId"));
				dao.update("common.file.updateFile", p);
			}
			// 신규/수정 파일 사용 처리
			if ("C".equals(fileCrud) || "U".equals(fileCrud)) {
				Map<String, Object> p = new HashMap<>();
				p.put("useYn", "Y");
				p.put("delYn", "N");
				p.put("fileGroupCodeCd", "ESG_INDEX");
				p.put("fileGroupKey", map.get("indexSeq"));
				p.put("fileSeq", map.get("fileSeq"));
				p.put("userId", map.get("userId"));
				dao.update("common.file.updateFile", p);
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

}
