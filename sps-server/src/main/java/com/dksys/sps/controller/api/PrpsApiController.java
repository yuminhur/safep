package com.dksys.sps.controller.api;

import com.dksys.sps.api.domain.ApiPagingRtnMsg;
import com.dksys.sps.api.domain.ApiRtnMsg;
import com.dksys.sps.api.domain.SessionVO;
import com.dksys.sps.exception.BizException;
import com.dksys.sps.service.ProposalService;
import com.dksys.sps.util.GEUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.net.URLEncoder;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Log4j2
@RequiredArgsConstructor
@RestController
@RequestMapping("/sps/api/proposal")
public class PrpsApiController {

	private final ProposalService service;

	@Operation(summary = "신고 등록", description = "신고 등록하기(저장)")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "OK !!"),
			@ApiResponse(responseCode = "400", description = "BAD REQUEST !!"),
			@ApiResponse(responseCode = "404", description = "NOT FOUND !!"),
			@ApiResponse(responseCode = "500", description = "INTERNAL SERVER ERROR !!") })

	@PostMapping(value = "registerComment.sp")
	public ApiRtnMsg<Map<String, Object>> registerComment(@RequestParam Map<String, Object> paramMap,
			@RequestPart MultipartFile[] files, @RequestPart MultipartFile[] images) throws BizException {

		SessionVO session = GEUtil.getSessionVO();
		log.debug("#### 댓글 등록 session: {}", session);
		Date now = new Date();

		paramMap.put("regDt", now);
		paramMap.put("delYn", "N");
		paramMap.put("createDt", now);

		paramMap.put("userId", session.getUserId());

		log.debug("#### 댓글 등록 paramMap: \n{}", paramMap);

		// 댓글 등록
		this.service.registerComment(paramMap, files, images);

		ApiRtnMsg<Map<String, Object>> rtnMsg = new ApiRtnMsg<>();
		return rtnMsg;

	}

	// 댓글 수정
	@PostMapping(value = "updateComment.sp")
	public ApiRtnMsg<Map<String, Object>> updateComment(@RequestParam Map<String, Object> paramMap,
			@RequestPart MultipartFile[] files, @RequestPart MultipartFile[] images) throws BizException {

		SessionVO session = GEUtil.getSessionVO();
		log.debug("#### 댓글 등록 session: {}", session);
		Date now = new Date();

		paramMap.put("regDt", now);
		paramMap.put("delYn", "N");
		paramMap.put("createDt", now);

		paramMap.put("userId", session.getUserId());

		log.debug("#### 댓글 수정 paramMap: \n{}", paramMap);

		// 댓글 등록
		this.service.updateComment(paramMap, files, images);

		ApiRtnMsg<Map<String, Object>> rtnMsg = new ApiRtnMsg<>();
		return rtnMsg;

	}

	@PostMapping(value = "updateReply.sp")
	public ApiRtnMsg<Map<String, Object>> updateReply(@RequestParam Map<String, Object> paramMap,
			@RequestPart MultipartFile[] files, @RequestPart MultipartFile[] images) throws BizException {

		SessionVO session = GEUtil.getSessionVO();
		log.debug("#### 대댓글 수정 session: {}", session);
		Date now = new Date();

		paramMap.put("regDt", now);
		paramMap.put("delYn", "N");
		paramMap.put("createDt", now);

		paramMap.put("userId", session.getUserId());

		log.debug("#### 대댓글 수정 paramMap: \n{}", paramMap);

		// 답글 등록
		this.service.updateReply(paramMap, files, images);

		ApiRtnMsg<Map<String, Object>> rtnMsg = new ApiRtnMsg<>();
		return rtnMsg;

	}

	@PostMapping(value = "registerReply.sp")
	public ApiRtnMsg<Map<String, Object>> registerReply(@RequestParam Map<String, Object> paramMap,
			@RequestPart MultipartFile[] files, @RequestPart MultipartFile[] images) throws BizException {

		SessionVO session = GEUtil.getSessionVO();
		log.debug("#### 대댓글 등록 session: {}", session);
		Date now = new Date();

		paramMap.put("regDt", now);
		paramMap.put("delYn", "N");
		paramMap.put("createDt", now);

		paramMap.put("userId", session.getUserId());

		log.debug("#### 대댓글 등록 paramMap: \n{}", paramMap);

		// 답글 등록
		this.service.registerReply(paramMap, files, images);

		ApiRtnMsg<Map<String, Object>> rtnMsg = new ApiRtnMsg<>();
		return rtnMsg;

	}

	// 좋아요 기능
	@PostMapping(value = "addLike.sp")
	public ApiRtnMsg<Map<String, Object>> addLike(@RequestBody Map<String, Object> paramMap) throws BizException {

		// 좋아요 기능
		ApiRtnMsg<Map<String, Object>> rtnMsg = new ApiRtnMsg<>();
		Map<String, Object> rtnMap = this.service.addLike(paramMap);
		rtnMsg.setRtnData(rtnMap);
		return rtnMsg;
	}

	// 좋아요 기능
	@PostMapping(value = "deleteFeel.sp")
	public ApiRtnMsg<Map<String, Object>> updateFeel(@RequestBody Map<String, Object> paramMap) throws BizException {

		// 좋아요 기능
		ApiRtnMsg<Map<String, Object>> rtnMsg = new ApiRtnMsg<>();
		Map<String, Object> rtnMap = this.service.deleteFeel(paramMap);
		rtnMsg.setRtnData(rtnMap);
		return rtnMsg;
	}

	// 댓글 삭제 기능
	@PostMapping(value = "deleteReply.sp")
	public ApiRtnMsg<Map<String, Object>> deleteReply(@RequestBody Map<String, Object> paramMap) throws BizException {

		// 좋아요 기능
		ApiRtnMsg<Map<String, Object>> rtnMsg = new ApiRtnMsg<>();
		Map<String, Object> rtnMap = this.service.deleteReply(paramMap);
		rtnMsg.setRtnData(rtnMap);
		return rtnMsg;
	}

	@PostMapping(value = "register.sp")
	public ApiRtnMsg<Map<String, Object>> register(@RequestParam Map<String, Object> paramMap,
			@RequestPart MultipartFile[] images, @RequestPart MultipartFile[] actionImages,
			 @RequestPart MultipartFile[] attechFiles) throws BizException {

		SessionVO session = GEUtil.getSessionVO();

		log.debug("#### 신고 등록 session: {}", session);

		Date now = new Date();

		paramMap.put("statusCd", "0200");
		paramMap.put("regDt", now);
		paramMap.put("delYn", "N");
		paramMap.put("createDt", now);

		paramMap.put("userId", session.getUserId());

		boolean isAction = "Y".equals(paramMap.get("selfActionYn"));
		if (isAction) {
			paramMap.put("actionOrgId", paramMap.get("orgId"));
			paramMap.put("actionOrgNm", paramMap.get("orgNm"));
			paramMap.put("actionUserId", paramMap.get("userId"));
			paramMap.put("actionUserNm", paramMap.get("userNm"));
			if (StringUtils.isEmpty(paramMap.get("actionDt"))) {
				LocalDate date = LocalDate.now();
				paramMap.put("actionDt", date.toString());
			}
		} else {
			paramMap.put("actionOrgId", null);
			paramMap.put("actionOrgNm", null);
			paramMap.put("actionUserId", null);
			paramMap.put("actionUserNm", null);
			paramMap.put("actionDt", null);
			paramMap.put("actionContent", null);
		}

		log.debug("#### 신고 등록 paramMap: \n{}", paramMap);

		//this.service.register(paramMap, images, actionImages);
		this.service.register(paramMap, images, actionImages, attechFiles);

		ApiRtnMsg<Map<String, Object>> rtnMsg = new ApiRtnMsg<>();
		return rtnMsg;
	}
	
	
	@PostMapping(value = "updater.sp")
	public ApiRtnMsg<Map<String, Object>> updater(@RequestParam Map<String, Object> paramMap,
			@RequestPart MultipartFile[] images, @RequestPart MultipartFile[] actionImages,
			@RequestPart MultipartFile[] newAttechFiles) throws BizException { //, @RequestParam("removeAttechFiles") Map<String, Object> removeAttechFiles

		SessionVO session = GEUtil.getSessionVO();

		log.debug("#### 신고 수정 session: {}", session);

		Date now = new Date();

		paramMap.put("statusCd", "0200");
		paramMap.put("regDt", now);
		paramMap.put("delYn", "N");
		paramMap.put("createDt", now);

		paramMap.put("userId", session.getUserId());

		boolean isAction = "Y".equals(paramMap.get("selfActionYn"));
		if (isAction) {
			paramMap.put("actionOrgId", paramMap.get("orgId"));
			paramMap.put("actionOrgNm", paramMap.get("orgNm"));
			paramMap.put("actionUserId", paramMap.get("userId"));
			paramMap.put("actionUserNm", paramMap.get("userNm"));
			if (StringUtils.isEmpty(paramMap.get("actionDt"))) {
				LocalDate date = LocalDate.now();
				paramMap.put("actionDt", date.toString());
			}
		} else {
			paramMap.put("actionOrgId", null);
			paramMap.put("actionOrgNm", null);
			paramMap.put("actionUserId", null);
			paramMap.put("actionUserNm", null);
			paramMap.put("actionDt", null);
			paramMap.put("actionContent", null);
		}

		log.debug("#### 신고 등록 paramMap: \n{}", paramMap);

		this.service.updater(paramMap, images, actionImages,newAttechFiles);

		ApiRtnMsg<Map<String, Object>> rtnMsg = new ApiRtnMsg<>();
		return rtnMsg;
	}
	
	

	// 신고 현황 > 진행스텝 현황 조회
	@PostMapping("getStepStatus.sp")
	public ApiRtnMsg<Map<String, Object>> getStepStatus(@RequestBody Map<String, Object> paramMap) throws BizException {
		SessionVO session = GEUtil.getSessionVO();
		paramMap.put("stepCd", null);
		log.debug("#### 신고 현황 > 진행스텝 현황 조회 param: {}", paramMap);

		ApiRtnMsg<Map<String, Object>> rtnMsg = new ApiRtnMsg<>();
		Map<String, Object> rtnMap = this.service.getStepStatus(paramMap);
		rtnMsg.setRtnData(rtnMap);
		return rtnMsg;
	}

	// 신고 현황 > 목록 조회
	@PostMapping("getList.sp")
	public ApiPagingRtnMsg<Map<String, Object>> getList(@RequestBody Map<String, Object> paramMap) throws BizException {
		SessionVO session = GEUtil.getSessionVO();
		paramMap.put("userId", session.getUserId());
		log.debug("#### 신고 현황 > 목록 조회 param: {}", paramMap);

		ApiPagingRtnMsg<Map<String, Object>> rtnMsg = new ApiPagingRtnMsg<>();
		Map<String, Object> rtnMap = new HashMap<>();

		List<Map<String, Object>> resultList = this.service.getList(paramMap);

		if (resultList.isEmpty()) {
			rtnMsg.setTotalCount(0);
		} else {
			rtnMsg.setTotalCount(this.service.getListTotalCount(paramMap));
		}

		rtnMap.put("resultList", resultList);
		rtnMsg.setRtnData(rtnMap);
		return rtnMsg;
	}

	// 신고 현황 > 상세 팝업 > 상세 정보 조회
	@PostMapping("getDetail.sp")
	public ApiRtnMsg<Map<String, Object>> getDetail(@RequestBody Map<String, Object> paramMap) throws BizException {
		SessionVO session = GEUtil.getSessionVO();
		paramMap.put("userId", session.getUserId());
		log.debug("#### 신고 현황 > 상세 팝업 > 상세 정보 조회 param: {}", paramMap);

		ApiRtnMsg<Map<String, Object>> rtnMsg = new ApiRtnMsg<>();
		Map<String, Object> rtnMap = new HashMap<>();
		// 신고내용 세부 정보
		rtnMap.put("detail", this.service.getDetail(paramMap));
		// 종아요 및 댓글 개수
		rtnMap.put("detailCnts", this.service.getDetailCnts(paramMap));
		// 댓글 리스트
		rtnMap.put("commentList", this.service.getCommentList(paramMap));

		rtnMsg.setRtnData(rtnMap);
		return rtnMsg;
	}

	// 신고 현황 > 상세 팝업 > 신고 철회
	@PostMapping("withdraw.sp")
	public ApiRtnMsg<Map<String, Object>> withdraw(@RequestBody Map<String, Object> paramMap) throws BizException {
		ApiRtnMsg<Map<String, Object>> rtnMsg = new ApiRtnMsg<>();
		Map<String, Object> rtnMap = new HashMap<>();

		this.service.withdraw(paramMap);

		rtnMsg.setRtnData(rtnMap);
		return rtnMsg;
	}

	// 신고 현황 > 상세 팝업 > 미승인
	@PostMapping("refuse.sp")
	public ApiRtnMsg<Map<String, Object>> refuse(@RequestBody Map<String, Object> paramMap) throws BizException {
		ApiRtnMsg<Map<String, Object>> rtnMsg = new ApiRtnMsg<>();
		Map<String, Object> rtnMap = new HashMap<>();

		this.service.refuse(paramMap);

		rtnMsg.setRtnData(rtnMap);
		return rtnMsg;
	}

	// 신고 현황 > 상세 팝업 > 조치부서 배정
	@PostMapping("updateActionOrg.sp")
	public ApiRtnMsg<Map<String, Object>> updateActionOrg(@RequestBody Map<String, Object> paramMap)
			throws BizException {
		log.debug("#### 신고 현황 > 상세 팝업 > 조치부서 배정 param: {}", paramMap);

		ApiRtnMsg<Map<String, Object>> rtnMsg = new ApiRtnMsg<>();
		Map<String, Object> rtnMap = new HashMap<>();

		this.service.updateActionOrg(paramMap);

		rtnMsg.setRtnData(rtnMap);
		return rtnMsg;
	}

	// 신고 현황 > 상세 팝업 > 조치부서 재배정
	@PostMapping("updateReassignActionOrg.sp")
	public ApiRtnMsg<Map<String, Object>> updateReassignActionOrg(@RequestBody Map<String, Object> paramMap)
			throws BizException {
		log.debug("#### 신고 현황 > 상세 팝업 > 조치부서 재배정 param: {}", paramMap);

		ApiRtnMsg<Map<String, Object>> rtnMsg = new ApiRtnMsg<>();
		Map<String, Object> rtnMap = new HashMap<>();

		this.service.updateReassignActionOrg(paramMap);

		rtnMsg.setRtnData(rtnMap);
		return rtnMsg;
	}

	// 신고 현황 > 상세 팝업 > 조치자 배정
	@PostMapping("updateActionUser.sp")
	public ApiRtnMsg<Map<String, Object>> updateActionUser(@RequestBody Map<String, Object> paramMap)
			throws BizException {
		log.debug("#### 신고 현황 > 상세 팝업 > 조치자 배정 param: {}", paramMap);

		ApiRtnMsg<Map<String, Object>> rtnMsg = new ApiRtnMsg<>();
		Map<String, Object> rtnMap = new HashMap<>();

		this.service.updateActionUser(paramMap);

		rtnMsg.setRtnData(rtnMap);
		return rtnMsg;
	}

	// 조치내용 등록
	@PostMapping(value = "updateActionDetail.sp")
	public ApiRtnMsg<Map<String, Object>> updateActionDetail(@RequestParam Map<String, Object> paramMap,
			@RequestPart MultipartFile[] images) throws BizException {
		log.debug("#### 조치내용 등록 paramMap: \n{}", paramMap);

		this.service.updateActionDetail(paramMap, images);

		ApiRtnMsg<Map<String, Object>> rtnMsg = new ApiRtnMsg<>();
		return rtnMsg;
	}

	@PostMapping(value = "updateActionOrgApproved.sp")
	public ApiRtnMsg<Map<String, Object>> updateActionOrgApproved(@RequestBody Map<String, Object> paramMap)
			throws BizException {
		this.service.updateActionOrgApproved(paramMap);

		ApiRtnMsg<Map<String, Object>> rtnMsg = new ApiRtnMsg<>();
		return rtnMsg;
	}

	@PostMapping(value = "updateToComplete.sp")
	public ApiRtnMsg<Map<String, Object>> updateToComplete(@RequestBody Map<String, Object> paramMap)
			throws BizException {
		this.service.updateToComplete(paramMap);

		ApiRtnMsg<Map<String, Object>> rtnMsg = new ApiRtnMsg<>();
		return rtnMsg;
	}

	@PostMapping(value = "deleteProposal.sp")
	public ApiRtnMsg<Map<String, Object>> deleteProposal(@RequestBody Map<String, Object> paramMap)
			throws BizException {
		this.service.deleteProposal(paramMap);
		ApiRtnMsg<Map<String, Object>> rtnMsg = new ApiRtnMsg<>();
		return rtnMsg;
	}

	// 사업장 신고현황 통계
	@PostMapping("getWorkAreaStepStatus.sp")
	public ApiRtnMsg<Map<String, Object>> getWorkAreaStepStatus(@RequestBody Map<String, Object> paramMap)
			throws BizException {
		log.debug("#### 사업장 신고현황 통계 param: {}", paramMap);

		ApiRtnMsg<Map<String, Object>> rtnMsg = new ApiRtnMsg<>();
		rtnMsg.setRtnData(this.service.getWorkAreaStepStatus(paramMap));
		return rtnMsg;
	}

	// 사업장 신고현황 통계 > 공장별 상세 화면 > 담당 부서별 진행현황
	@PostMapping("getOrgStepStatusByPlace1Cd.sp")
	public ApiRtnMsg<Map<String, Object>> getOrgStepStatusByPlace1Cd(@RequestBody Map<String, Object> paramMap)
			throws BizException {
		log.debug("#### 사업장 신고현황 통계 param: {}", paramMap);

		ApiRtnMsg<Map<String, Object>> rtnMsg = new ApiRtnMsg<>();
		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("statusList", this.service.getOrgStepStatusByPlace1Cd(paramMap));
		rtnMsg.setRtnData(rtnMap);
		return rtnMsg;
	}
	
	// 첨부파일 다운로드
	@GetMapping("/public/downloadAttechFile.sp")
	public ResponseEntity<Resource> downloadAttechFile(@RequestParam String id) throws BizException {
		
		String pSeq = id.split("-")[0];
		String orderNo = id.split("-")[1];
		
		Map<String, Object> paramMap = new HashMap<>();
		paramMap.put("proposalSeq", pSeq);
		paramMap.put("orderNo", orderNo);
		
		Map<String, Object> resultMap = this.service.downloadAttechFile(paramMap);
		Path filePath = Paths.get(resultMap.get("serverFilePath")+"/"+resultMap.get("serverFileNm"));
	    try {
	    	
		      Resource resource = new UrlResource(filePath.toUri());
		      if (resource.exists() == false || resource.isFile() == false) {
		        throw new Exception("file not found : " + filePath.toString());
		      }
		      
		      String filename = URLEncoder.encode(resultMap.get("originFileNm").toString(), "UTF-8").replaceAll("\\+", "%20");
				return ResponseEntity.ok()
	                    .contentType(MediaType.APPLICATION_OCTET_STREAM)
	                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; fileName=\"" + filename + "\";")
	                    .body(resource);
				
	    }  catch (Exception e) {
		      throw new RuntimeException("다운로드 실패 : " + filePath.toString());
	    }
	}

}
