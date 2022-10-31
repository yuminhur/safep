package com.dksys.shem.web.prps.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.swing.text.StyledEditorKit.ItalicAction;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.dksys.shem.api.domain.RtnMsg;
import com.dksys.shem.api.feign.service.ShemMainFeignService;
import com.dksys.shem.exception.BizException;
import com.dksys.shem.util.XUtil;
import com.dksys.shem.web.cmon.vo.FileVO;

@Service("prpsRegService")
public class PrpsRegServiceImpl implements PrpsRegService {
	private final Logger log = LogManager.getLogger(this.getClass());
	
	@Resource(name = "sqlSessionTemplate")
	private SqlSessionTemplate dao;

	@Autowired
	private ShemMainFeignService shemMainFeignService;

	public Map<String, Object> searchPrpsRegInfo(Map<String, Object> params) throws BizException {

		List<Map<String, Object>> filesInfo = dao.selectList("file.searchFilesInfo", params);

		List<String> filesNo = new ArrayList<>();

//		for(int i = 0; i < filesInfo.size(); i++) {
//			filesNo.add(String.valueOf(filesInfo.get(i).get("fileNo")));
//		}

		Iterator<Map<String, Object>> it = filesInfo.iterator();

		while (it.hasNext()) {
			filesNo.add(String.valueOf(it.next().get("fileNo")));
		}
		;

		log.info("jcw filesNo :: {} ", filesNo);

		// 임시 주석
		if ( filesNo != null && filesNo.size() > 0 ) {
			RtnMsg<Map<String, Object>> rtnMsgTest = shemMainFeignService.searchFileInfo(filesNo.get(0));
		}
		
//		RtnMsg<Map<String, Object>> rtnMsg = shemMainFeignService.searchFile(filesNo);
		
		// jcw 임시
//		String fileNo = "25";
		RtnMsg<Map<String, Object>> rtnMsg = shemMainFeignService.searchFileTest(params);

		List<Map<String, Object>> filesList = new ArrayList<>();
		log.info("jcw filesNo rtnMsg :: {} ", rtnMsg);
		if ("00".equals(rtnMsg.getRtnCd()) && null != rtnMsg.getRtnData()) {
			log.info("jcw filesNo if rtnMsg.getRtnData() :: {} ", rtnMsg.getRtnData());
			filesList = (List) rtnMsg.getRtnData().get("filesList");
		}
		if (rtnMsg.getRtnCd() == "00") {
			log.info("jcw filesNo if rtnMsg == 00 ");
		}

		Map<String, Object> prpsRegInfo = new HashMap<>();
		prpsRegInfo.put("filesList", filesList);
		prpsRegInfo.put("filesNo", filesInfo);
		prpsRegInfo.put("prpsInfo", dao.selectOne("prps.prpsReg.searchPrpsRegInfo", params));

		log.info("jcw prpsRegInfo :: {} ", prpsRegInfo);

		return prpsRegInfo;

	}
	
	public Map<String, Object> searchFileFeign(Map<String, Object> params) throws BizException {

		List<Map<String, Object>> filesInfo = dao.selectList("file.searchFilesInfo", params);

		List<String> filesNo = new ArrayList<>();

//		for(int i = 0; i < filesInfo.size(); i++) {
//			filesNo.add(String.valueOf(filesInfo.get(i).get("fileNo")));
//		}

		Iterator<Map<String, Object>> it = filesInfo.iterator();

		while (it.hasNext()) {
			
			filesNo.add(String.valueOf(it.next().get("fileNo")));

			log.info("jcw it filesNo :: {} ", filesNo);
		}
		;

		log.info("jcw filesNo :: {} ", filesNo);

		// 임시 주석		
//		RtnMsg<Map<String, Object>> rtnMsg = shemMainFeignService.searchFile(filesNo);
		
		// jcw 임시
//		String fileNo = "25";
		log.info("jcw prps Service Impl params :: {} ", params);
		RtnMsg<Map<String, Object>> rtnMsg = shemMainFeignService.searchFileFeign(params);

		List<Map<String, Object>> filesList = new ArrayList<>();
		log.info("jcw filesNo rtnMsg :: {} ", rtnMsg);
		if ("00".equals(rtnMsg.getRtnCd()) && null != rtnMsg.getRtnData()) {
			log.info("jcw filesNo if rtnMsg.getRtnData() :: {} ", rtnMsg.getRtnData());
			filesList = (List) rtnMsg.getRtnData().get("filesList");
		}
		if (rtnMsg.getRtnCd() == "00") {
			log.info("jcw filesNo if rtnMsg == 00 ");
		}

		Map<String, Object> prpsRegInfo = new HashMap<>();
		prpsRegInfo.put("filesList", filesList);
		prpsRegInfo.put("filesNo", filesInfo);
		prpsRegInfo.put("prpsInfo", dao.selectOne("prps.prpsReg.searchPrpsRegInfo", params));

		log.info("jcw prpsRegInfo :: {} ", prpsRegInfo);

		return prpsRegInfo;

	}

	public void deletePrpsRegInfo(Map<String, Object> params) throws BizException {

		int cnt = 0;
		cnt = dao.update("prps.prpsReg.deletePrpsRegInfo", params);

		if (cnt != 1) {
			throw new BizException("ECOM999", new String[] { "제안 삭제 처리 중 오류가 발생하였습니다." });
		}

	}

	public void savePrpsRegInfo(MultipartFile[] cntnFiles, MultipartFile[] befrFiles, MultipartFile[] aftrFiles,
			MultipartFile[] atchFiles, Map<String, Object> params) throws BizException {

		log.debug("prpsRegServiceImpl(cntnFiles얌):" + cntnFiles.length);
		log.debug("prpsRegServiceImpl(befrFiles얌):" + befrFiles.length);
		log.debug("prpsRegServiceImpl(aftrFiles얌):" + aftrFiles.length);
		log.debug("prpsRegServiceImpl(atchFiles얌):" + atchFiles.length);
		log.debug("prpsRegServiceImpl(params얌):" + params);

//		FileVO fileVo = new FileVO();
//		
//		fileVo.setFiles(cntnFiles);
//		fileVo.setImgTypeCd("CNTN");
//		fileVo.setSubDiv("PRPS");
//		fileVo.setSysDivCd("SPS");
//		
//		FileVO fileVo1 = new FileVO();
//		
//		fileVo1.setFiles(befrFiles);
//		fileVo1.setImgTypeCd("BEFR");
//		fileVo1.setSubDiv("PRPS");
//		fileVo1.setSysDivCd("SPS");
//		
//		FileVO fileVo2 = new FileVO();			
//		
//		fileVo2.setFiles(aftrFiles);
//		fileVo2.setImgTypeCd("AFTR");
//		fileVo2.setSubDiv("PRPS");
//		fileVo2.setSysDivCd("SPS");
//		
//		FileVO fileVo3 = new FileVO();
//		
//		fileVo3.setFiles(atchFiles);
//		fileVo3.setImgTypeCd("ATCH");
//		fileVo3.setSubDiv("PRPS");
//		fileVo3.setSysDivCd("SPS");
//		
//		shemMainFeignService.filesUploadTest(fileVo 리스트로);
		
		
		
		int cnt = 0;
		
		if(XUtil.isEmpty(String.valueOf(params.get("prpsNo")))) {
			
			cnt = dao.insert("prps.prpsReg.insertPrpsRegInfo", params);
			
		} else {
			
			cnt = dao.update("prps.prpsReg.updatePrpsRegInfo", params);
			
		}
		
		if(cnt != 1) {
			throw new BizException("ECOM999", new String[] {"제안 저장 처리 중 오류가 발생하였습니다."});
		}

		String subDiv = "PRPS";

		if (cntnFiles.length != 0) {

			RtnMsg<List<String>> rtnMsg = new RtnMsg<>();

			rtnMsg = shemMainFeignService.filesUpload(cntnFiles, subDiv);

			if (!"00".equals(rtnMsg.getRtnCd())) {

				throw new BizException("ECOM999", new String[] {"파일 업로드 처리 중 에러가 발생하였습니다."});
				
			} else {
				// TB_SPS_IMG_FILE 저장 처리
				params.put("imgTypeCd", "CNTN");

				log.info("jcw for 전 params :: {} ", params);
				for (String fileNo : rtnMsg.getRtnData()) {
					params.put("fileNo", fileNo);
					dao.insert("file.insertTbSpsImgFile", params);
				}
			}
		}

		if (befrFiles.length != 0) {

			RtnMsg<List<String>> rtnMsg = new RtnMsg<>();

			rtnMsg = shemMainFeignService.filesUpload(befrFiles, subDiv);

			if (!"00".equals(rtnMsg.getRtnCd())) {
				
				throw new BizException("ECOM999", new String[] {"파일 업로드 처리 중 에러가 발생하였습니다."});
				
			} else {
				// TB_SPS_IMG_FILE 저장 처리
				params.put("imgTypeCd", "BEFR");

				log.info("jcw for 전 params :: {} ", params);
				for (String fileNo : rtnMsg.getRtnData()) {
					params.put("fileNo", fileNo);
					dao.insert("file.insertTbSpsImgFile", params);
				}
			}

		}

		if (aftrFiles.length != 0) {

			RtnMsg<List<String>> rtnMsg = new RtnMsg<>();

			rtnMsg = shemMainFeignService.filesUpload(aftrFiles, subDiv);

			if (!"00".equals(rtnMsg.getRtnCd())) {
				
				throw new BizException("ECOM999", new String[] {"파일 업로드 처리 중 에러가 발생하였습니다."});
				
			} else {
				// TB_SPS_IMG_FILE 저장 처리
				params.put("imgTypeCd", "AFTR");

				log.info("jcw for 전 params :: {} ", params);
				for (String fileNo : rtnMsg.getRtnData()) {
					params.put("fileNo", fileNo);
					dao.insert("file.insertTbSpsImgFile", params);
				}
			}
		}

		if (atchFiles.length != 0) {

			RtnMsg<List<String>> rtnMsg = new RtnMsg<>();

			rtnMsg = shemMainFeignService.filesUpload(atchFiles, subDiv);

			if (!"00".equals(rtnMsg.getRtnCd())) {
				
				throw new BizException("ECOM999", new String[] {"파일 업로드 처리 중 에러가 발생하였습니다."});
				
			} else {
				// TB_SPS_ATCH_FILE 저장 처리
//				params.put("imgTypeCd", "ATCH");

				log.info("jcw for 전 params :: {} ", params);
				for (String fileNo : rtnMsg.getRtnData()) {
					params.put("fileNo", fileNo);
					dao.insert("file.insertTbSpsAtchFile", params);
				}
			}
		}

		List<String> delFilesNo = (List<String>) params.get("delFileList");

		log.info("jcw delFilesNo :: {} ", delFilesNo);
		
		if(delFilesNo.size() > 0) {
			RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
			rtnMsg = shemMainFeignService.deleteFiles(delFilesNo);
			
			if (!"00".equals(rtnMsg.getRtnCd())) {
				
				throw new BizException("ECOM999", new String[] {"파일삭제 처리 중 에러가 발생하였습니다."});
				
			} else {
				
				// TB_SPS_IMG_FILE, TB_SPS_ATCH_FILE DEL_YN = 'Y' 처리
				log.info("jcw for 전 params :: {} ", params);
				for (String fileNo : delFilesNo) {
					params.put("fileNo", fileNo);
					dao.update("file.deleteTbSpsImgFile", params);
					dao.update("file.deleteTbSpsAtchFile", params);
				}
			}
		}
	}
}
