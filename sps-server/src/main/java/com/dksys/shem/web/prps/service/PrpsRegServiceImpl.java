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

@Service("prpsRegService")
public class PrpsRegServiceImpl implements PrpsRegService {
	private final Logger log = LogManager.getLogger(this.getClass());
	
	@Resource(name = "sqlSessionTemplate")
	private SqlSessionTemplate dao;
	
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
	
	public void savePrpsRegInfo(MultipartFile[] cntnFiles,
								  MultipartFile[] befrFiles, 
								  MultipartFile[] aftrFiles, 
								  MultipartFile[] atchFiles,
								  Map<String, Object> params) throws BizException {
		
		log.debug("prpsRegServiceImpl(cntnFiles얌):"+cntnFiles.length);
		log.debug("prpsRegServiceImpl(befrFiles얌):"+befrFiles.length);
		log.debug("prpsRegServiceImpl(aftrFiles얌):"+aftrFiles.length);
		log.debug("prpsRegServiceImpl(atchFiles얌):"+atchFiles.length);
		log.debug("prpsRegServiceImpl(params얌):"+params);
		
		if(cntnFiles.length != 0) {
			String sysDivCd 	= "SPS";
			String subDiv 		= "PRPS";
			shemMainFeignService.filesUpload(cntnFiles, sysDivCd, subDiv, "CNTN");
		}
		if(befrFiles.length != 0) {
			String sysDivCd 	= "SPS";
			String subDiv 		= "PRPS";
			shemMainFeignService.filesUpload(befrFiles, sysDivCd, subDiv, "BEFR");
		}
		if(aftrFiles.length != 0) {
			String sysDivCd 	= "SPS";
			String subDiv 		= "PRPS";
			shemMainFeignService.filesUpload(aftrFiles, sysDivCd, subDiv, "AFTR");
		}
		if(atchFiles.length != 0) {
			String sysDivCd 	= "SPS";
			String subDiv 		= "PRPS";
			shemMainFeignService.filesUpload(atchFiles, sysDivCd, subDiv, "ATCH");
		}
		
//		int cnt = 0;
//		cnt = dao.insert("prps.prpsReg.insertPrpsRegInfo", params);
//		
//		if(cnt != 1) {
//			throw new BizException("ECOM999", new String[] {"제안 저장 처리 중 오류가 발생하였습니다."});
//		}
	}
}

