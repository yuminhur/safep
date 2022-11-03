package com.dksys.shem.web.prps.service;

import java.util.ArrayList;
import java.util.HashMap;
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
import com.dksys.shem.util.XUtil;
import com.dksys.shem.web.prps.vo.SpsPrpsRegVO;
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
	private ShemMainFeignService shemMainFeignService;
	
	@Autowired
	private PrpsHistService prpsHistService;

	public Map<String, Object> searchPrpsRegInfo(Map<String, Object> params) throws BizException {

		List<Map<String, Object>> filesInfo = dao.selectList("file.searchFilesInfo", params);

		List<String> filesNo = new ArrayList<>();
		Iterator<Map<String, Object>> it = filesInfo.iterator();
		while (it.hasNext()) {
			filesNo.add(String.valueOf(it.next().get("fileNo")));
		}

		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		// 임시 주석
		if ( filesNo != null && filesNo.size() > 0 ) {
			rtnMsg = shemMainFeignService.searchFile(filesNo);
		}
		
//		RtnMsg<Map<String, Object>> rtnMsg = shemMainFeignService.searchFile(filesNo);
		
		List<Map<String, Object>> filesList = new ArrayList<>();
		if ("00".equals(rtnMsg.getRtnCd()) && null != rtnMsg.getRtnData()) {
			filesList = (List) rtnMsg.getRtnData().get("filesList");
		}
		if (rtnMsg.getRtnCd() == "00") {
			log.info("jcw filesNo if rtnMsg == 00 ");
		}

		Map<String, Object> prpsRegInfo = new HashMap<>();
		prpsRegInfo.put("filesList", filesList);
		prpsRegInfo.put("filesNo", filesInfo);
		prpsRegInfo.put("prpsInfo", dao.selectOne("prps.prpsReg.searchPrpsRegInfo", params));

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

		// ShemMainFeignClient 에서 @ModelAttribute 사용 시 FileVo 형태로도 Multipart 와 Json 타입의 파라미터를 감싸서 보낼 수 있음. local에서 확인. 다만 feignClient 와 fileUpload 관련 인프라 이슈로 인해 마무리 못함.. ㅠㅠ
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
//		shemMainFeignService.filesUploadTest(fileVo 리스트로 );
		
		log.info("jcw params 전 :: {} ", params);
		String prevStatCd = String.valueOf(params.get("prpsPrcsStatCd"));
		params.put("prpsPrcsStatCd", this.setPrpsPrcsStatCd(params));
		log.info("jcw params 후 :: {} ", params);
		
		int cnt = 0;
		
		if(XUtil.isEmpty(String.valueOf(params.get("prpsNo")))) {
			
			cnt = dao.insert("prps.prpsReg.insertPrpsRegInfo", params);
			
		} else {
			
			cnt = dao.update("prps.prpsReg.updatePrpsRegInfo", params);
			
		}
		
		if(cnt != 1) {
			throw new BizException("ECOM999", new String[] {"제안 저장 처리 중 오류가 발생하였습니다."});
		}
		
		prpsHistService.saveTbSpsPrcsStatHist(this.convertPrcsStatHistVO(params, prevStatCd));
		prpsHistService.saveTbSpsGradChngHist(this.convertGradChngHistVO(params));
		// 결재(승인) 처리 시에 승인 이력 쌓기..
		if("Y".equals(params.get("aprvYn"))) {
			prpsHistService.saveTbSpsAprvHist(this.convertAprvHistVO(params, prevStatCd));
		}
		
		// 제안진행상태코드가 010인 아닌 것.. 추가적인 보완 필요
		if(!"010".equals(params.get("prpsPrcsStatCd")) && !XUtil.isEmpty(String.valueOf(params.get("chrgOrgId")))) {
			prpsHistService.saveTbSpsAltnHist(this.convertAltnHistVO(params));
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
				for (String fileNo : rtnMsg.getRtnData()) {
					params.put("fileNo", fileNo);
					dao.insert("file.insertTbSpsAtchFile", params);
				}
			}
		}
		
		List<String> delFilesNo = (List<String>) params.get("delFileList");
		
		if(delFilesNo.size() > 0) {
			RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
			
			rtnMsg = shemMainFeignService.deleteFiles(delFilesNo);
			
			if (!"00".equals(rtnMsg.getRtnCd())) {
				
				throw new BizException("ECOM999", new String[] {"파일삭제 처리 중 에러가 발생하였습니다."});
				
			} else {				
				// TB_SPS_IMG_FILE, TB_SPS_ATCH_FILE DEL_YN = 'Y' 처리
				for (String fileNo : delFilesNo) {
					params.put("fileNo", fileNo);
					dao.update("file.deleteTbSpsImgFile", params);
					dao.update("file.deleteTbSpsAtchFile", params);
				}
			}
		}
	}
	
	private String setPrpsPrcsStatCd(Map<String, Object> params) throws BizException {
		
		String rtnCd = null;		
		String statCd = String.valueOf(params.get("prpsPrcsStatCd"));		
		SpsPrpsRegVO vo = this.convertParamsToVO(params);
		
		log.info("jcw statCd :: {} ", statCd);
		log.info("jcw params :: {} ", params);
		
		// 임시저장 상태(10)(화면에서 임시저장 버튼으로 전달 받은 값으로 세팅)
		if("010".equals(statCd)) {
			rtnCd = "010";
		}
		
		// 접수등록 상태(20) -> 본인개선여부 Y = 개선완료등록(70) / 담당자까지 입력 = 배정완료(40) / 담당부서만 입력 = 배정진행(30)
		else if("020".equals(statCd)) {
			if("Y".equals(vo.getMyImprYn())) {
				if(XUtil.isEmpty(vo.getImprBefrCntn()) || XUtil.isEmpty(vo.getImprAftrCntn())) {
					throw new BizException("ECOM999", new String[] {"본인개선 여부 선택 시 개선 전/후 내용 입력은 필수입니다."});
				}
				rtnCd = "070";
			} else if(!XUtil.isEmpty(vo.getChrgOrgId()) && !XUtil.isEmpty(vo.getChrgUserId())) {
				rtnCd = "040";
			} else if(!XUtil.isEmpty(vo.getChrgOrgId()) && XUtil.isEmpty(vo.getChrgUserId())) {
				rtnCd = "030";
			} else {
				rtnCd = "020";
			}
		}
		
		// 배정진행 상태(30) -> 담당자까지 입력 = 배정완료(40)
		else if("030".equals(statCd)) {
			if(!XUtil.isEmpty(vo.getChrgOrgId()) && !XUtil.isEmpty(vo.getChrgUserId())) {
				rtnCd = "040";
			} else {
				rtnCd = "030";
			}
		}
		
		// 배정완료 상태(40) -> 담당자가 개선전 내용 입력 = 개선계획작성중(50)
		else if("040".equals(statCd)) {
			if(!XUtil.isEmpty(vo.getImprBefrCntn())) {
				rtnCd = "050";
			} else {
				rtnCd = "040";
			}			
		}
		
		// 개선계획작성중 상태(50) -> 담당부서 팀장이 승인 = 개선계획등록완료(60)
		else if("050".equals(statCd)) {
			if("Y".equals(vo.getAprvYn())) {
				rtnCd = "060";
			} else {
				rtnCd = "050";				
			}			
		}
		
		// 개선계획등록완료 상태(60) -> 담당자가 개선후내용 입력 = 개선완료등록(70)
		else if("060".equals(statCd)) {
			if(!XUtil.isEmpty(vo.getImprAftrCntn())) {
				rtnCd = "070";
			} else {
				rtnCd = "060";
			}	
		}
		
		// 개선완료등록 상태(70) -> 안전환경기획팀이 승인 = 개선완료확인중(80)
		else if("070".equals(statCd)) {
			if("Y".equals(vo.getAprvYn())) {
				rtnCd = "080";
			} else {
				rtnCd = "070";				
			}				
		}
		
		// 개선완료확인중 상태(80) -> 담당부서 팀장이 최종 승인 = 개선완료(90)
		else if("080".equals(statCd)) {
			if("Y".equals(vo.getAprvYn())) {
				rtnCd = "090";
			} else {
				rtnCd = "080";				
			}
		}
		
		// 개선완료 상태(90)(화면에서 담당부서 팀장이 최종 승인 버튼으로 전달 받은 값으로 세팅)
		else if("090".equals(statCd)) {
			rtnCd = "090";
		}
		
		return rtnCd;
	}
	
	private SpsPrpsRegVO convertParamsToVO(Map<String, Object> params) {
		
		SpsPrpsRegVO vo = new SpsPrpsRegVO();
		
		vo.setPrpsNo(String.valueOf(params.get("prpsNo")));
		vo.setPrpsPrcsStatCd(String.valueOf(params.get("prpsPrcsStatCd")));
		vo.setPrprDvsnOrgId(String.valueOf(params.get("prprDvsnOrgId")));
		vo.setPrprDvsnOrgNm(String.valueOf(params.get("prprDvsnOrgNm")));
		vo.setPrprMailAddr(String.valueOf(params.get("prprMailAddr")));
		vo.setPrpsUserId(String.valueOf(params.get("prpsUserId")));
		vo.setPrpsUserNm(String.valueOf(params.get("prpsUserNm")));
		vo.setPrpsTypeCd(String.valueOf(params.get("prpsTypeCd")));
		vo.setSafeGradCd(String.valueOf(params.get("safeGradCd")));
		vo.setWorkAreaCd(String.valueOf(params.get("workAreaCd")));
		vo.setDetlPlac(String.valueOf(params.get("detlPlac")));
		vo.setMyImprYn(String.valueOf(params.get("myImprYn")));
		vo.setPrpsTitl(String.valueOf(params.get("prpsTitl")));
		vo.setPrpsCntn(String.valueOf(params.get("prpsCntn")));
		vo.setImprPlan(String.valueOf(params.get("imprPlan")));
		vo.setImprBefrCntn(String.valueOf(params.get("imprBefrCntn")));
		vo.setImprAftrCntn(String.valueOf(params.get("imprAftrCntn")));
		vo.setPrpsRegDt(String.valueOf(params.get("prpsRegDt")));
		vo.setEpctCplDt(String.valueOf(params.get("epctCplDt")));
		vo.setRealCplDt(String.valueOf(params.get("realCplDt")));
		vo.setBlngOrgNm1(String.valueOf(params.get("blngOrgNm1")));
		vo.setBlngOrgNm2(String.valueOf(params.get("blngOrgNm2")));
		vo.setBlngOrgNm3(String.valueOf(params.get("blngOrgNm3")));
		vo.setChrgOrgId(String.valueOf(params.get("chrgOrgId")));
		vo.setChrgOrgNm(String.valueOf(params.get("chrgOrgNm")));
		vo.setChrgUserId(String.valueOf(params.get("chrgUserId")));
		vo.setChrgUserNm(String.valueOf(params.get("chrgUserNm")));
		vo.setAltnDt(String.valueOf(params.get("altnDt")));
		vo.setAprvYn(String.valueOf(params.get("aprvYn")));
		
		return vo;		
	}
	
	private TbSpsPrcsStatHistVO convertPrcsStatHistVO(Map<String, Object> params, String prevStatCd) {
		
		TbSpsPrcsStatHistVO prcsStatHistVO = new TbSpsPrcsStatHistVO();
		
		prcsStatHistVO.setPrpsNo(String.valueOf(params.get("prpsNo")));
		prcsStatHistVO.setPrevSeq(String.valueOf(params.get("prcsStatSeq")));
		prcsStatHistVO.setPrevPrcsStatCd(prevStatCd);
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

	private TbSpsAprvHistVO convertAprvHistVO(Map<String, Object> params, String prevStatCd) {
		
		TbSpsAprvHistVO aprvHistVO = new TbSpsAprvHistVO();
		
		aprvHistVO.setPrpsNo(String.valueOf(params.get("prpsNo")));
		aprvHistVO.setPrevSeq(String.valueOf(params.get("aprvSeq")));
		aprvHistVO.setPrevPrcsStatCd(prevStatCd);
		aprvHistVO.setPrcsStatCd(String.valueOf(params.get("PrpsPrcsStatCd")));
		aprvHistVO.setPrcsStatNm(String.valueOf(params.get("prcsStatNm")));
		aprvHistVO.setAprvStatCd(String.valueOf(params.get("aprvStatCd")));
		aprvHistVO.setAprvStatNm(String.valueOf(params.get("aprvStatNm")));
		aprvHistVO.setAprvStatNm(String.valueOf(params.get("aprvUserId")));
		aprvHistVO.setAprvStatNm(String.valueOf(params.get("aprvUserNm")));
		aprvHistVO.setAprvDt(String.valueOf(params.get("aprvDt")));
		aprvHistVO.setResn(String.valueOf(params.get("resn")));
		
		return aprvHistVO;
		
	}
	
	private TbSpsAltnHistVO convertAltnHistVO(Map<String, Object> params) {
		
		TbSpsAltnHistVO altnHistVO = new TbSpsAltnHistVO();
		
		altnHistVO.setPrpsNo(String.valueOf(params.get("prpsNo")));
		altnHistVO.setPrevSeq(String.valueOf(params.get("altnSeq")));
		altnHistVO.setChrgOrgId(String.valueOf(params.get("chrgOrgId")));
		altnHistVO.setChrgOrgNm(String.valueOf(params.get("chrgOrgNm")));
		altnHistVO.setChrgUserId(String.valueOf(params.get("chrgUserId")));
		altnHistVO.setChrgUserNm(String.valueOf(params.get("chrgUserNm")));
		altnHistVO.setAltnDt(String.valueOf(params.get("altnDt")));
		
		return altnHistVO;
		
	}
	
}
