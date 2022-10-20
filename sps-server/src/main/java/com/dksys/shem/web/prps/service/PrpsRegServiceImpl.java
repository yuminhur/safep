package com.dksys.shem.web.prps.service;

import java.util.Map;
import javax.annotation.Resource;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.dksys.shem.api.feign.service.ShemMainFeignService;
import com.dksys.shem.exception.BizException;
import com.dksys.shem.util.XUtil;
import com.dksys.shem.web.cmon.vo.FileVO;
import com.dksys.shem.web.prps.vo.TbSpsAltnHistVO;
import com.dksys.shem.web.prps.vo.TbSpsAprvHistVO;
import com.dksys.shem.web.prps.vo.TbSpsGradChngHistVO;
import com.dksys.shem.web.prps.vo.TbSpsPrcsStatHistVO;

@Service("prpsRegService")
public class PrpsRegServiceImpl implements PrpsRegService {
	
	private final Logger log = LogManager.getLogger(this.getClass());
	
	@Resource(name = "sqlSessionTemplate")
	private SqlSessionTemplate dao;
	
	@Autowired
	private PrpsHistService prpsHistService;
	
	@Autowired
	private ShemMainFeignService shemMainFeignService;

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
	
	public void insertPrpsRegInfo(MultipartFile[] cntnFiles,
								  MultipartFile[] befrFiles, 
								  MultipartFile[] aftrFiles, 
								  MultipartFile[] atchFiles,
								  Map<String, Object> params) throws BizException {
		log.debug("prpsRegServiceImpl(cntnFiles얌):"+cntnFiles.length);
		log.debug("prpsRegServiceImpl(befrFiles얌):"+befrFiles.length);
		log.debug("prpsRegServiceImpl(aftrFiles얌):"+aftrFiles.length);
		log.debug("prpsRegServiceImpl(atchFiles얌):"+atchFiles.length);
		log.debug("prpsRegServiceImpl(params얌):"+params);
		
		FileVO cntnFileVO = new FileVO();
		cntnFileVO.setFiles(cntnFiles);
		cntnFileVO.setImgTypeCd("CNTN");
		cntnFileVO.setSysDivCd("SPS");
		cntnFileVO.setSubDiv("PRPS");
		shemMainFeignService.filesUpload(cntnFileVO);
		
		FileVO befrFileVO = new FileVO();
		befrFileVO.setFiles(befrFiles);
		befrFileVO.setImgTypeCd("BEFR");
		befrFileVO.setSysDivCd("SPS");
		befrFileVO.setSubDiv("PRPS");
		shemMainFeignService.filesUpload(befrFileVO);
		
		FileVO aftrFileVO = new FileVO();
		aftrFileVO.setFiles(aftrFiles);
		aftrFileVO.setImgTypeCd("AFTR");
		aftrFileVO.setSysDivCd("SPS");
		aftrFileVO.setSubDiv("PRPS");
		shemMainFeignService.filesUpload(aftrFileVO);
		
		FileVO atchFileVO = new FileVO();
		atchFileVO.setFiles(atchFiles);
		atchFileVO.setImgTypeCd("ATCH");
		atchFileVO.setSysDivCd("SPS");
		atchFileVO.setSubDiv("PRPS");
		shemMainFeignService.filesUpload(atchFileVO);
		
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
		
		// 제안진행상태코드가 010인 아닌 것과 안진행상태코드가 020이면서 본인개선여부가 N인 것은 제외.
		if(!"010".equals(params.get("prpsPrcsStatCd")) && !("020".equals(params.get("prpsPrcsStatCd")) && "N".equals(params.get("myImprYn")))) {
			prpsHistService.saveTbSpsAltnHist(this.convertAltnHistVO(params));
		}
		
	}
	
	private TbSpsPrcsStatHistVO convertPrcsStatHistVO(Map<String, Object> params) {
		
		TbSpsPrcsStatHistVO prcsStatHistVO = new TbSpsPrcsStatHistVO();
		
		prcsStatHistVO.setPrpsNo(String.valueOf(params.get("prpsNo")));
		prcsStatHistVO.setPrevSeq(String.valueOf(params.get("prcsStatSeq")));
		prcsStatHistVO.setPrcsStatCd(String.valueOf(params.get("prpsPrcsStatCd")));
		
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
		aprvHistVO.setPrcsStatCd(String.valueOf(params.get("PrpsPrcsStatCd")));
		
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
