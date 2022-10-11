package com.dongkuk.eim.web.stnd.service;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;

import com.dongkuk.eim.exception.BizException;

@Service("CmonCdMngService")
public class CmonCdMngServiceImpl implements CmonCdMngService
{
	private final Logger log = LogManager.getLogger(this.getClass());
			
	@Resource(name="sqlSessionTemplate")
	private SqlSessionTemplate dao;
	
	// 공통_코드_관리 조회 : cmonCdGrp
	public List<Map<String, Object>> searchCmonCdGrpList(Map<String, Object> params) throws BizException
	{
		return dao.selectList("stnd.cmonCdMng.searchCmonCdGrpList", params);
	}
	
	// 공통_코드_관리 중복 체크 : cmonCdGrp
	public int chkDupSaveBase(Map<String, Object> params) 	throws BizException
	{
		return dao.selectOne("stnd.cmonCdMng.chkDupSaveBase", params);
	}
	
	// 공통_코드_관리 저장 : cmonCdGrp
	public void saveCmonCdGrpList(List<Map<String, Object>> params) throws BizException
	{
		for(int i = 0; i < params.size(); i++) {
		
			switch(String.valueOf(params.get(i).get("crud"))) {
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
	public void insertCmonCdGrpList(Map<String, Object> params) throws BizException
	{
		int cnt = 0;		
		cnt = dao.insert("stnd.cmonCdMng.insertCmonCdGrpList", params);
		
		if(cnt == 0) {
			throw new BizException("ECOM999", new String[]{"그룹 코드 저장이 실패하였습니다."});
		}
	}
	
	// 공통_코드_관리 저장 : cmonCdGrp update
	public void updateCmonCdGrpList(Map<String, Object> params) throws BizException
	{
		int cnt = 0;		
		cnt = dao.update("stnd.cmonCdMng.updateCmonCdGrpList", params);
		
		if(cnt == 0) {
			throw new BizException("ECOM999", new String[]{"그룹 코드 수정이 실패하였습니다."});
		}
	}
	
	// 공통_코드_관리 저장 : cmonCdGrp delete
	public void deleteCmonCdGrpList(Map<String, Object> params) throws BizException
	{
		int cnt = 0;		
		cnt = dao.update("stnd.cmonCdMng.deleteCmonCdGrpList", params);
		
		if(cnt == 0) {
			throw new BizException("ECOM999", new String[]{"그룹 코드 삭제가 실패하였습니다."});
		}
	}
		
	// 공통_코드_관리 조회 : cmonCdSpec
	public List<Map<String, Object>> searchCmonCdSpecList(Map<String, Object> params) throws BizException
	{
		return dao.selectList("stnd.cmonCdMng.searchCmonCdSpecList", params);
	}
	
	// 공통_코드_관리 중복 체크 : cmonCdSpec
	public int chkDupSaveDetl(Map<String, Object> params) 	throws BizException
	{
		return dao.selectOne("stnd.cmonCdMng.chkDupSaveDetl", params);
	}
	
	// 공통_코드_관리 저장 : cmonCdSpec
	public void saveCmonCdSpecList(List<Map<String, Object>> params) throws BizException
	{
		for(int i = 0; i < params.size(); i++) {
		
			switch(String.valueOf(params.get(i).get("crud"))) {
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
	public void insertCmonCdSpecList(Map<String, Object> params) throws BizException
	{
		int cnt = 0;		
		cnt = dao.insert("stnd.cmonCdMng.insertCmonCdSpecList", params);
		
		if(cnt == 0) {
			throw new BizException("ECOM999", new String[]{"공통_코드 상세 저장이 실패하였습니다."});
		}
	}
	
	// 공통_코드_관리 저장 : cmonCdSpec update
	public void updateCmonCdSpecList(Map<String, Object> params) throws BizException
	{
		int cnt = 0;		
		cnt = dao.update("stnd.cmonCdMng.updateCmonCdSpecList", params);
		
		if(cnt == 0) {
			throw new BizException("ECOM999", new String[]{"공통_코드 상세 수정이 실패하였습니다."});
		}
	}
	
	// 공통_코드_관리 저장 : cmonCdSpec delete
	public void deleteCmonCdSpecList(Map<String, Object> params) throws BizException
	{
		int cnt = 0;		
		cnt = dao.update("stnd.cmonCdMng.deleteCmonCdSpecList", params);
		
		if(cnt == 0) {
			throw new BizException("ECOM999", new String[]{"공통_코드 상세 삭제가 실패하였습니다."});
		}
	}
	
}
