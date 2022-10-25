package com.dksys.shem.web.prps.service;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.dksys.shem.api.domain.RtnMsg;
import com.dksys.shem.api.feign.service.ShemMainFeignService;
import com.dksys.shem.exception.BizException;
import com.dksys.shem.web.cmon.vo.FileVO;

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

		RtnMsg<List<String>> rtnMsg = new RtnMsg<>();
		
		String subDiv = "PRPS";
		
		if(cntnFiles.length != 0) {		
			
			rtnMsg = shemMainFeignService.filesUpload(cntnFiles, subDiv);
			
//			FileVO fileVo = new FileVO();
//			
//			fileVo.setFiles(cntnFiles);
//			fileVo.setImgTypeCd("CNTN");
//			fileVo.setSubDiv("PRPS");
//			fileVo.setSysDivCd("SPS");
//			
//			FileVO fileVo1 = new FileVO();
//			
//			fileVo1.setFiles(befrFiles);
//			fileVo1.setImgTypeCd("BEFR");
//			fileVo1.setSubDiv("PRPS");
//			fileVo1.setSysDivCd("SPS");
//			
//			FileVO fileVo2 = new FileVO();			
//			
//			fileVo2.setFiles(aftrFiles);
//			fileVo2.setImgTypeCd("AFTR");
//			fileVo2.setSubDiv("PRPS");
//			fileVo2.setSysDivCd("SPS");
//			
//			FileVO fileVo3 = new FileVO();
//			
//			fileVo3.setFiles(atchFiles);
//			fileVo3.setImgTypeCd("ATCH");
//			fileVo3.setSubDiv("PRPS");
//			fileVo3.setSysDivCd("SPS");
//			
//			shemMainFeignService.filesUploadTest(fileVo 리스트로);
					
			if(!"00".equals(rtnMsg.getRtnCd())) {
				// rollback
			} else {
				// TB_SPS_IMG_FILE 저장 처리
				params.put("imgTypeCd", "CNTN");

				log.info("jcw for 전 params :: {} ", params);
				for(String fileNo : rtnMsg.getRtnData()) {
					params.put("fileNo", fileNo);
					dao.insert("file.insertTbSpsImgFile", params);
				}
			}			
		}
		
		if(befrFiles.length != 0) {
			shemMainFeignService.filesUpload(befrFiles, subDiv);
		}
		
		if(aftrFiles.length != 0) {
			shemMainFeignService.filesUpload(aftrFiles, subDiv);
		}
		
		if(atchFiles.length != 0) {
			shemMainFeignService.filesUpload(atchFiles, subDiv);
		}
		
//		int cnt = 0;
//		cnt = dao.insert("prps.prpsReg.insertPrpsRegInfo", params);
//		
//		if(cnt != 1) {
//			throw new BizException("ECOM999", new String[] {"제안 저장 처리 중 오류가 발생하였습니다."});
//		}
	}
}

