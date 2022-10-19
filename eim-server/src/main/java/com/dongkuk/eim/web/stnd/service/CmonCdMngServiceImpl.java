package com.dongkuk.eim.web.stnd.service;

import com.dongkuk.eim.exception.BizException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

@Service
public class CmonCdMngServiceImpl implements CmonCdMngService {

	private final Logger log = LogManager.getLogger(this.getClass());

	@Resource(name = "sqlSessionTemplate")
	private SqlSessionTemplate dao;

	// 공통코드 > 코드그룹 조회
	@Override
	public List<Map<String, Object>> getParentCodeList(Map<String, Object> params) throws BizException {
		return dao.selectList("code.selectParentCodeList", params);
	}

	// 공통코드 > 코드 목록 조회(사용 중만)
	@Override
	public List<Map<String, Object>> getCodeList(Map<String, Object> params) throws BizException {
		return dao.selectList("code.selectCodeList", params);
	}

	// 공통코드 > 코드 목록 조회(상세정보/미사용 포함)
	@Override
	public List<Map<String, Object>> getCodeListAll(Map<String, Object> params) throws BizException {
		return dao.selectList("code.selectCodeListAll", params);
	}

	// 공통_코드_관리 중복 체크 : cmonCdGrp
	public int chkDupSaveBase(Map<String, Object> params) throws BizException {
		return dao.selectOne("code.chkDupSaveBase", params);
	}

	// 공통_코드_관리 저장 : cmonCdGrp
	public void saveParentCodeList(List<Map<String, Object>> params) throws BizException {
		for (int i = 0; i < params.size(); i++) {
			switch (String.valueOf(params.get(i).get("crud"))) {
				case "I":
					this.insertCmonCdGrpList(params.get(i));
					break;
				case "U":
					this.updateCmonCdGrpList(params.get(i));
					break;
				//			case "D":
				//				cmonCdMngService.deleteCmonCdGrpList(params.get(i));
				//			break;
			}
		}
	}

	// 공통_코드_관리 저장 : cmonCdGrp insert
	public void insertCmonCdGrpList(Map<String, Object> params) throws BizException {
		int cnt = 0;
		cnt = dao.insert("code.insertCmonCdGrpList", params);

		if (cnt == 0) {
			throw new BizException("ECOM999", new String[]{"그룹 코드 저장이 실패하였습니다."});
		}
	}

	// 공통_코드_관리 저장 : cmonCdGrp update
	public void updateCmonCdGrpList(Map<String, Object> params) throws BizException {
		int cnt = 0;
		cnt = dao.update("code.updateCmonCdGrpList", params);

		if (cnt == 0) {
			throw new BizException("ECOM999", new String[]{"그룹 코드 수정이 실패하였습니다."});
		}
	}

	// 공통_코드_관리 저장 : cmonCdGrp delete
	public void deleteCmonCdGrpList(Map<String, Object> params) throws BizException {
		int cnt = 0;
		cnt = dao.update("code.deleteCmonCdGrpList", params);

		if (cnt == 0) {
			throw new BizException("ECOM999", new String[]{"그룹 코드 삭제가 실패하였습니다."});
		}
	}


	// 공통_코드_관리 중복 체크 : cmonCdSpec
	public int chkDupSaveDetl(Map<String, Object> params) throws BizException {
		return dao.selectOne("code.chkDupSaveDetl", params);
	}

	// 공통_코드_관리 저장 : cmonCdSpec
	public void saveCmonCdSpecList(List<Map<String, Object>> params) throws BizException {
		for (int i = 0; i < params.size(); i++) {

			switch (String.valueOf(params.get(i).get("crud"))) {
				case "I":
					this.insertCmonCdSpecList(params.get(i));
					break;
				case "U":
					this.updateCmonCdSpecList(params.get(i));
					break;
				//			case "D":
				//				cmonCdMngService.deleteCmonCdSpecList(params.get(i));
				//			break;
			}
		}
	}

	// 공통_코드_관리 저장 : cmonCdSpec insert
	public void insertCmonCdSpecList(Map<String, Object> params) throws BizException {
		int cnt = 0;
		cnt = dao.insert("code.insertCmonCdSpecList", params);

		if (cnt == 0) {
			throw new BizException("ECOM999", new String[]{"공통_코드 상세 저장이 실패하였습니다."});
		}
	}

	// 공통_코드_관리 저장 : cmonCdSpec update
	public void updateCmonCdSpecList(Map<String, Object> params) throws BizException {
		int cnt = 0;
		cnt = dao.update("code.updateCmonCdSpecList", params);

		if (cnt == 0) {
			throw new BizException("ECOM999", new String[]{"공통_코드 상세 수정이 실패하였습니다."});
		}
	}

	// 공통_코드_관리 저장 : cmonCdSpec delete
	public void deleteCmonCdSpecList(Map<String, Object> params) throws BizException {
		int cnt = 0;
		cnt = dao.update("code.deleteCmonCdSpecList", params);

		if (cnt == 0) {
			throw new BizException("ECOM999", new String[]{"공통_코드 상세 삭제가 실패하였습니다."});
		}
	}

}
