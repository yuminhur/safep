package com.dksys.shem.web.prps.service;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;

import com.dksys.shem.api.domain.SessionVO;
import com.dksys.shem.exception.BizException;
import com.dksys.shem.util.GEUtil;
import com.dksys.shem.util.XUtil;
import com.dksys.shem.web.prps.vo.TbSpsAltnHistVO;
import com.dksys.shem.web.prps.vo.TbSpsAprvHistVO;
import com.dksys.shem.web.prps.vo.TbSpsGradChngHistVO;
import com.dksys.shem.web.prps.vo.TbSpsPrcsStatHistVO;

@Service("prpsHistService")
public class PrpsHistServiceImpl implements PrpsHistService
{
	@Resource(name="sqlSessionTemplate")
	private SqlSessionTemplate dao;
	
	// 이력 리스트 
	public List<Map<String, String>> selectTbSpsPrcsStatHistList(TbSpsPrcsStatHistVO params)
	{
		return dao.selectList("prps.prpsHist.selectTbSpsPrcsStatHistList", params);
	}
	
	public List<Map<String, String>> selectTbSpsGradChngHistList(TbSpsGradChngHistVO params)
	{
		return dao.selectList("prps.prpsHist.selectTbSpsGradChngHistList", params);
	}
	
	public List<Map<String, String>> selectTbSpsAltnHistList(TbSpsAltnHistVO params)
	{
		return dao.selectList("prps.prpsHist.selectTbSpsAltnHistList", params);
	}
	
	public List<Map<String, String>> selectTbSpsAprvHistList(TbSpsAprvHistVO params)
	{
		return dao.selectList("prps.prpsHist.selectTbSpsAprvHistList", params);
	}
	
	// 이력 단건 조회
	public Map<String, String> selectTbSpsPrcsStatHist(TbSpsPrcsStatHistVO params)
	{
		return dao.selectOne("prps.prpsHist.selectTbSpsPrcsStatHist", params);
	}
	
	public Map<String, String> selectTbSpsGradChngHist(TbSpsGradChngHistVO params)
	{
		return dao.selectOne("prps.prpsHist.selectTbSpsGradChngHist", params);
	}
	
	public Map<String, String> selectTbSpsAltnHist(TbSpsAltnHistVO params)
	{
		return dao.selectOne("prps.prpsHist.selectTbSpsAltnHist", params);
	}
	
	public Map<String, String> selectTbSpsAprvHist(TbSpsAprvHistVO params)
	{
		return dao.selectOne("prps.prpsHist.selectTbSpsAprvHist", params);
	}
	
	// 이력 저장
	public void saveTbSpsPrcsStatHist(TbSpsPrcsStatHistVO params) throws BizException
	{
		if ( XUtil.isEmpty(params.getPrpsNo()) ) {
			throw new BizException("VALID.001", new String[] {"제안번호"});
		}
		
		if ( XUtil.isEmpty(params.getPrevSeq()) ) {
			throw new BizException("VALID.001", new String[] {"진행상태이력 순번"});
		}
		
		if ( XUtil.isEmpty(params.getPrcsStatCd()) ) {
			throw new BizException("VALID.001", new String[] {"진행상태코드"});
		}
		
		Map<String, String> rslt = this.selectTbSpsPrcsStatHist(params);
		boolean saveYn = false;
		if ( rslt == null || rslt.isEmpty() ) {
			saveYn = true;
		} else {
			if ( rslt.get("seq").equals(params.getPrevSeq()) ) {
				if ( !rslt.get("prcsStatcd").equals(params.getPrevPrcsStatCd()) ) {
					saveYn = true;
				}
			} else {
				throw new BizException("ECOM999", new String[] {"진행상태가 변경되었습니다.\n조회 후 다시 저장하시기 바랍니다."});
			}
		}
		
		if ( saveYn ) {
			SessionVO session = GEUtil.getSessionVO();
			params.setCreatUserId(session.getUserId());
			params.setUpdateUserId(session.getUserId());
			dao.insert("prps.prpsHist.saveTbSpsPrcsStatHist", params);
		}
	}
	
	public void saveTbSpsGradChngHist(TbSpsGradChngHistVO params) throws BizException
	{
		if ( XUtil.isEmpty(params.getPrpsNo()) ) {
			throw new BizException("VALID.001", new String[] {"제안번호"});
		}
		
		if ( XUtil.isEmpty(params.getPrevSeq()) ) {
			throw new BizException("VALID.001", new String[] {"안전등급변경이력 순번"});
		}
		
		if ( XUtil.isEmpty(params.getSafeGradCd()) ) {
			throw new BizException("VALID.001", new String[] {"안전등급"});
		}
				
		Map<String, String> rslt = this.selectTbSpsGradChngHist(params);
		boolean saveYn = false;
		if ( rslt == null || rslt.isEmpty() ) {
			saveYn = true;
		} else {
			if ( rslt.get("seq").equals(params.getPrevSeq()) ) {
				if ( !rslt.get("safeGradCd").equals(params.getSafeGradCd()) ) {
					saveYn = true;
				}
			} else {
				throw new BizException("ECOM999", new String[] {"안전등급이 변경되었습니다.\n조회 후 다시 저장하시기 바랍니다."});
			}
		}
		
		if ( saveYn ) {
			SessionVO session = GEUtil.getSessionVO();
			params.setCreatUserId(session.getUserId());
			params.setUpdateUserId(session.getUserId());
			dao.insert("prps.prpsHist.saveTbSpsGradChngHist", params);
		}
	}
	
	public void saveTbSpsAltnHist(TbSpsAltnHistVO params) throws BizException
	{
		if ( XUtil.isEmpty(params.getPrpsNo()) ) {
			throw new BizException("VALID.001", new String[] {"제안번호"});
		}
		
		if ( XUtil.isEmpty(params.getPrevSeq()) ) {
			throw new BizException("VALID.001", new String[] {"배정이력 순번"});
		}
		
		if ( XUtil.isEmpty(params.getChrgOrgId()) && XUtil.isEmpty(params.getChrgUserId()) ) {
			throw new BizException("VALID.001", new String[] {"담당자정보"});
		}
		
		Map<String, String> rslt = this.selectTbSpsAltnHist(params);
		boolean saveYn = false;
		if ( rslt == null || rslt.isEmpty() ) {
			saveYn = true;
		} else {
			if ( rslt.get("seq").equals(params.getPrevSeq()) ) {
				if ( !rslt.get("chrgOrgId").equals(params.getChrgOrgId()) || !rslt.get("chrgUserId").equals(params.getChrgUserId()) ) {
					saveYn = true;
				}
			} else {
				throw new BizException("ECOM999", new String[] {"담당자 및 담당부서가 변경되었습니다.\n조회 후 다시 저장하시기 바랍니다."});
			}
		}
		
		if ( saveYn ) {
			SessionVO session = GEUtil.getSessionVO();
			params.setCreatUserId(session.getUserId());
			params.setUpdateUserId(session.getUserId());
			dao.insert("prps.prpsHist.saveTbSpsAltnHist", params);
		}			
	}
	
	public void saveTbSpsAprvHist(TbSpsAprvHistVO params) throws BizException
	{
		if ( XUtil.isEmpty(params.getPrpsNo()) ) {
			throw new BizException("VALID.001", new String[] {"제안번호"});
		}
		
		if ( XUtil.isEmpty(params.getPrevSeq()) ) {
			throw new BizException("VALID.001", new String[] {"승인이력 순번"});
		}
		
		if ( XUtil.isEmpty(params.getPrcsStatCd()) ) {
			throw new BizException("VALID.001", new String[] {"진행상태코드"});
		}
		
		if ( XUtil.isEmpty(params.getAprvStatCd()) ) {
			throw new BizException("VALID.001", new String[] {"승인상태"});
		}
		
//		if ( XUtil.isEmpty(params.getAprvUserId()) ) {
//			throw new BizException("VALID.001", new String[] {"승인자정보"});
//		}
		
		Map<String, String> rslt = this.selectTbSpsAprvHist(params);
		boolean saveYn = false;
		if ( rslt == null || rslt.isEmpty() ) {
			saveYn = true;
		} else {
			if ( rslt.get("seq").equals(params.getPrevSeq()) ) {
				if ( !rslt.get("prcsStatcd").equals(params.getPrevPrcsStatCd()) ) {
					saveYn = true;
				}
			} else {
				throw new BizException("ECOM999", new String[] {"진행상태가 변경되었습니다.\n조회 후 다시 저장하시기 바랍니다."});
			}
		}
		
		if ( saveYn ) {
			SessionVO session = GEUtil.getSessionVO();
			params.setCreatUserId(session.getUserId());
			params.setUpdateUserId(session.getUserId());
			dao.insert("prps.prpsHist.saveTbSpsAprvHist", params);
		}
	}
}
