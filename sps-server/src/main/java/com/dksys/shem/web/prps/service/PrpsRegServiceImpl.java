package com.dksys.shem.web.prps.service;

import java.util.Map;
import javax.annotation.Resource;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.dksys.shem.exception.BizException;
import com.dksys.shem.util.XUtil;
import com.dksys.shem.web.prps.vo.TbSpsAltnHistVO;
import com.dksys.shem.web.prps.vo.TbSpsAprvHistVO;
import com.dksys.shem.web.prps.vo.TbSpsGradChngHistVO;
import com.dksys.shem.web.prps.vo.TbSpsPrcsStatHistVO;

@Service("prpsRegService")
public class PrpsRegServiceImpl implements PrpsRegService {
	
	@Resource(name = "sqlSessionTemplate")
	private SqlSessionTemplate dao;
	
	@Autowired
	private PrpsHistService prpsHistService;

	public Map<String, Object> searchPrpsRegInfo(Map<String, Object> params) throws BizException {		
		
		return dao.selectOne("prps.prpsReg.searchPrpsRegInfo", params);
		
	}
	
	public void deletePrpsRegInfo(Map<String, Object> params) throws BizException {
		
		int cnt = 0;		
		cnt = dao.update("prps.prpsReg.deletePrpsRegInfo", params);
		
		if(cnt != 1) {
			throw new BizException("ECOM999", new String[] {"제안 삭제 처리 중 오류가 발생하였습니다."});
		}
		
	}
	
	public void savePrpsRegInfo(Map<String, Object> params) throws BizException {
		
		int cnt = 0;
		
		String prpsNo = String.valueOf(params.get("prpsNo"));
		if(XUtil.isEmpty(prpsNo)) {
			cnt = dao.insert("prps.prpsReg.insertPrpsRegInfo", params);
		} else {
			cnt = dao.update("prps.prpsReg.updatePrpsRegInfo", params);
		}
		
		if(cnt != 1) {
			throw new BizException("ECOM999", new String[] {"제안 저장 처리 중 오류가 발생하였습니다."});
		}

		prpsHistService.saveTbSpsPrcsStatHist(this.convertPrcsStatHistVO(params));
		prpsHistService.saveTbSpsGradChngHist(this.convertGradChngHistVO(params));
		// 결재(승인) 처리 시에 승인 이력 쌓기..
//		prpsHistService.saveTbSpsAprvHist(this.convertAprvHistVO(params));
		prpsHistService.saveTbSpsAltnHist(this.convertAltnHistVO(params));
		
	}
	
	private TbSpsPrcsStatHistVO convertPrcsStatHistVO(Map<String, Object> params) {
		
		TbSpsPrcsStatHistVO prcsStatHistVO = new TbSpsPrcsStatHistVO();
		
		prcsStatHistVO.setPrpsNo(String.valueOf(params.get("prpsNo")));
		prcsStatHistVO.setPrevSeq(String.valueOf(params.get("prcsStatSeq")));
		prcsStatHistVO.setPrcsStatCd(String.valueOf(params.get("prcsStatCd")));
		
		return prcsStatHistVO ;
		
	}
	
	private TbSpsGradChngHistVO convertGradChngHistVO(Map<String, Object> params) {
		
		TbSpsGradChngHistVO gradChngHistVO = new TbSpsGradChngHistVO();
		
		gradChngHistVO.setPrpsNo(String.valueOf(params.get("prpsNo")));
		gradChngHistVO.setPrevSeq(String.valueOf(params.get("gradChngSeq")));
		gradChngHistVO.setSafeGradCd(String.valueOf(params.get("safeGradCd")));
		
		return gradChngHistVO;
		
	}

	private TbSpsAprvHistVO convertAprvHistVO(Map<String, Object> params) {
		
		TbSpsAprvHistVO aprvHistVO = new TbSpsAprvHistVO();
		
		aprvHistVO.setPrpsNo(String.valueOf(params.get("prpsNo")));
		aprvHistVO.setPrevSeq(String.valueOf(params.get("aprvSeq")));
		aprvHistVO.setPrcsStatCd(String.valueOf(params.get("prcsStatCd")));
		
		return aprvHistVO;
		
	}
	
	private TbSpsAltnHistVO convertAltnHistVO(Map<String, Object> params) {
		
		TbSpsAltnHistVO altnHistVO = new TbSpsAltnHistVO();
		
		altnHistVO.setPrpsNo(String.valueOf(params.get("prpsNo")));
		altnHistVO.setPrevSeq(String.valueOf(params.get("altnSeq")));
		altnHistVO.setChrgOrgId(String.valueOf(params.get("chrgOrgId")));
		altnHistVO.setChrgUserId(String.valueOf(params.get("chrgUserId")));
		
		return altnHistVO;
		
	}
}
