package com.dksys.sps.service;

import com.dksys.sps.exception.BizException;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.annotation.Resource;

import org.mybatis.spring.SqlSessionTemplate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.dksys.sps.util.EncryptUtil;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

import com.dksys.sps.constants.TeamInfo;

@Log4j2
@RequiredArgsConstructor
@Service
public class ProposalServiceImpl implements ProposalService {

	@Resource(name = "sqlSessionTemplate")
	private SqlSessionTemplate dao;

	@Resource(name = "mainSqlSessionTemplate")
	private SqlSessionTemplate mainDao;

	private final FileService fileService;

	private final Logger logger = LoggerFactory.getLogger(this.getClass());

	private final String SYS_DIV = System.getProperty("spring.profiles.active");

	// 모바일 앱 > 버전 조회 API
	public Map<String, String> getAppInfo() {
		List<Map<String, Object>> list = this.dao.selectList("proposal.getAppInfo");
		Map<String, String> map = list.stream()
				.collect(Collectors.toMap((m) -> (String) m.get("name"), (m) -> (String) m.get("value")));
		return map;
	}

	@Override
	public Map<String, Object> getFileInfo(Map<String, Object> paramMap) throws BizException {
		return this.dao.selectOne("proposal.getFileInfo", paramMap);
	};

	// 댓글 등록
	@Override
	public void registerComment(Map<String, Object> paramMap, MultipartFile[] files, MultipartFile[] images)
			throws BizException {

		String userId = (String) paramMap.get("userId");
		String proposalSeq = (String) paramMap.get("proposalSeq");
		// String state = (String) paramMap.get("state");

		this.dao.insert("proposal.registerComment", paramMap);
		long commentSeq = Long.valueOf(paramMap.get("newSeq").toString());

		if (images != null && images.length > 0) {
			// 파일, 이미지 등록 구분
			List<Map<String, Object>> imageList = this.fileService.uploadImages(images);

			for (Map<String, Object> map : imageList) {
				map.put("commentSeq", commentSeq);
				map.put("proposalSeq", proposalSeq);
				map.put("userId", userId);
				map.put("state", "I");

				dao.insert("proposal.registerCommentFile", map);
			}
		}

		/*
		 * if (files != null && files.length > 0) { //파일, 파일 등록 구분 List<Map<String,
		 * Object>> fileList = this.fileService.uploadFiles(files);
		 * 
		 * for (Map<String, Object> map : fileList) { map.put("commentSeq", commentSeq);
		 * map.put("proposalSeq", proposalSeq); map.put("userId", userId);
		 * map.put("state", "F");
		 * 
		 * dao.insert("proposal.registerCommentFile", map); } }
		 */

	}

	// 댓글 수정
	@Override
	public void updateComment(Map<String, Object> paramMap, MultipartFile[] files, MultipartFile[] images)
			throws BizException {

		String userId = (String) paramMap.get("userId");
		String commentSeq = (String) paramMap.get("commentSeq");
		String proposalSeq = (String) paramMap.get("proposalSeq");

		this.dao.update("proposal.updateComment", paramMap);

		// 이미지 선삭제처리
		this.dao.delete("proposal.deleteCommentFile", paramMap);

		if (images != null && images.length > 0) {
			// 파일, 이미지 등록 구분
			List<Map<String, Object>> imageList = this.fileService.uploadImages(images);

			for (Map<String, Object> map : imageList) {
				map.put("commentSeq", commentSeq);
				map.put("proposalSeq", proposalSeq);
				map.put("userId", userId);
				map.put("state", "I");
				dao.insert("proposal.registerCommentFile", map);

				// dao.update("proposal.updateCommentFile", map);
			}
		}

	};

	// 대댓글 수정
	@Override
	public void updateReply(Map<String, Object> paramMap, MultipartFile[] files, MultipartFile[] images)
			throws BizException {

		String userId = (String) paramMap.get("userId");
		String replySeq = (String) paramMap.get("replySeq");
		String proposalSeq = (String) paramMap.get("proposalSeq");

		this.dao.insert("proposal.updateReply", paramMap);

		// 이미지 선삭제처리
		this.dao.delete("proposal.deleteReplyFile", paramMap);

		if (images != null && images.length > 0) {
			List<Map<String, Object>> imageList = this.fileService.uploadImages(images);

			for (Map<String, Object> map : imageList) {
				map.put("replySeq", replySeq);
				map.put("proposalSeq", proposalSeq);
				map.put("userId", userId);
				map.put("state", "I");
				dao.insert("proposal.registerReplyFile", map);

				// dao.update("proposal.updateReplyFile", map);
			}
		}

	};

	// 대댓글 등록
	@Override
	public void registerReply(Map<String, Object> paramMap, MultipartFile[] files, MultipartFile[] images)
			throws BizException {

		String userId = (String) paramMap.get("userId");
		String commentSeq = (String) paramMap.get("commentSeq");
		String proposalSeq = (String) paramMap.get("proposalSeq");
		// String state = (String) paramMap.get("state");

		this.dao.insert("proposal.registerReply", paramMap);
		long replySeq = Long.valueOf(paramMap.get("newSeq").toString());

		if (images != null && images.length > 0) {
			List<Map<String, Object>> imageList = this.fileService.uploadImages(images);

			for (Map<String, Object> map : imageList) {
				map.put("commentSeq", commentSeq);
				map.put("replySeq", replySeq);
				map.put("proposalSeq", proposalSeq);
				map.put("userId", userId);
				map.put("state", "I");

				dao.insert("proposal.registerReplyFile", map);
			}
		}

		/*
		 * if (files != null && files.length > 0) { List<Map<String, Object>> fileList =
		 * this.fileService.uploadFiles(files);
		 * 
		 * for (Map<String, Object> map : fileList) { map.put("commentSeq", commentSeq);
		 * map.put("replySeq", replySeq); map.put("proposalSeq", proposalSeq);
		 * map.put("userId", userId); map.put("state", "F");
		 * 
		 * dao.insert("proposal.registerReplyFile", map); } }
		 */

	}

	// 좋아요 기능
	@Override
	public Map<String, Object> addLike(Map<String, Object> paramMap) throws BizException {
		int cnt = dao.selectOne("proposal.getLike", paramMap);

		Map<String, Object> returnMap = new HashMap<>();

		if (cnt > 0) {

			if (cnt == 1) {
				returnMap.put("status", cnt);
			} else {
				returnMap.put("status", "실패");
			}
		} else {
			dao.insert("proposal.addLike", paramMap);
			returnMap.put("status", "성공");

		}
		return returnMap;

	};

	// 좋아요 삭제 기능
	@Override
	public Map<String, Object> deleteFeel(Map<String, Object> paramMap) throws BizException {
		int cnt = 0;
		cnt = dao.delete("proposal.deleteFeel", paramMap);
		Map<String, Object> returnMap = new HashMap<>();

		if (cnt > 0) {
			returnMap.put("status", "성공");
		} else {
			returnMap.put("status", "실패");
		}
		return returnMap;
	};

	// 댓글 삭제 기능
	@Override
	public Map<String, Object> deleteReply(Map<String, Object> paramMap) throws BizException {

		String condition = (String) paramMap.get("str");
		int cnt = 0;
		if (condition.equals("comment")) {
			// 댓글
			cnt = dao.update("proposal.deleteComment", paramMap);

			if (cnt > 0) {
				// 대댓글 지우기
				cnt = dao.update("proposal.deleteReplys", paramMap);
			}

			// 댓글 파일 지우기
			dao.delete("proposal.commentDeleteFiles", paramMap);

		} else {
			// 대댓글 지우기
			cnt = dao.update("proposal.deleteReply", paramMap);

			// 댓글 파일 지우기
			dao.delete("proposal.replyDeleteFiles", paramMap);

		}

		Map<String, Object> returnMap = new HashMap<>();
		returnMap.put("status", "성공");
		return returnMap;
	};

	// 신고 등록
	@Override
	@Transactional
	public void register(Map<String, Object> paramMap, MultipartFile[] images, MultipartFile[] actionImages,
			MultipartFile[] attechFiles)throws BizException {
		String place1Cd = (String) paramMap.get("place1Cd");
		String orgId = (String) paramMap.get("orgId");

		String safetyTeamOrgId = null;
		String safetyTeamOrgNm = null;

		// 지주사 전환.sujeong
		switch (place1Cd) {
		case "0001":
			safetyTeamOrgId = TeamInfo.ORG_ID_HEAD.getValue();
			safetyTeamOrgNm = TeamInfo.ORG_NAME_HEAD.getValue();
			break;
		case "1200":
			// 동국제강 - 포항
			safetyTeamOrgId = TeamInfo.ORG_ID_PO.getValue();
			safetyTeamOrgNm = TeamInfo.ORG_NAME_PO.getValue();
			break;
		case "1300":
			// 동국제강 - 인천
			safetyTeamOrgId = TeamInfo.ORG_ID_IN.getValue();
			safetyTeamOrgNm = TeamInfo.ORG_NAME_IN.getValue();
			break;
		case "1400":
			// 동국제강 - 신평
			safetyTeamOrgId = TeamInfo.ORG_ID_SIN.getValue();
			safetyTeamOrgNm = TeamInfo.ORG_NAME_SIN.getValue();
			break;
		case "1500":
			// 동국제강 - 당진
			safetyTeamOrgId = TeamInfo.ORG_ID_DANG.getValue();
			safetyTeamOrgNm = TeamInfo.ORG_NAME_DANG.getValue();
			break;
		case "1600":
			// 동국씨엠 - 부산
			safetyTeamOrgId = TeamInfo.ORG_ID_BU.getValue();
			safetyTeamOrgNm = TeamInfo.ORG_NAME_BU.getValue();
			break;
		case "1800":
			// 동국씨엠 DKW50149869 -> DKW50149789 / -> Luxteel솔루션팀 장준영 부장 / 김재익 차장
			safetyTeamOrgId = TeamInfo.ORG_ID_DO.getValue();
			safetyTeamOrgNm = TeamInfo.ORG_NAME_DO.getValue();
			break;
		}

		paramMap.put("safetyTeamOrgId", safetyTeamOrgId);
		paramMap.put("safetyTeamOrgNm", safetyTeamOrgNm);

		this.dao.insert("proposal.register", paramMap);
		long seq = Long.valueOf(paramMap.get("newSeq").toString());

		log.debug("#### seq: {}", seq);

		if (images != null && images.length > 0) {
			List<Map<String, Object>> imageList = this.fileService.uploadImages(images);
			for (Map<String, Object> map : imageList) {
				map.put("proposalSeq", seq);
				map.put("typeCd", "10");
				map.put("userId", paramMap.get("userId"));

				dao.insert("proposal.registerImage", map);
			}
		}
		if (attechFiles != null && attechFiles.length > 0) {
			List<Map<String, Object>> fileList = this.fileService.uploadFiles(attechFiles);
			for (Map<String, Object> map : fileList) {
				map.put("proposalSeq", seq);
				map.put("typeCd", "30");
				map.put("userId", paramMap.get("userId"));

				dao.insert("proposal.registerImage", map);
			}
		}

		boolean isAction = "Y".equals((String) paramMap.get("selfActionYn"));
		if (isAction) {
			if (actionImages != null && actionImages.length > 0) {
				List<Map<String, Object>> imageList = this.fileService.uploadImages(actionImages);
				for (Map<String, Object> map : imageList) {
					map.put("proposalSeq", seq);
					map.put("typeCd", "20");
					map.put("userId", paramMap.get("userId"));

					this.dao.insert("proposal.registerImage", map);
				}
			}
		}
	}
	
	
	// 신고 수정
		@Override
		@Transactional
		public void updater(Map<String, Object> paramMap, MultipartFile[] images, MultipartFile[] actionImages,MultipartFile[] newAttechFiles)
				throws BizException {
			String place1Cd = (String) paramMap.get("place1Cd");
			String orgId = (String) paramMap.get("orgId");

			String safetyTeamOrgId = null;
			String safetyTeamOrgNm = null;

			// 지주사 전환.sujeong
			switch (place1Cd) {
			case "0001":
				safetyTeamOrgId = TeamInfo.ORG_ID_HEAD.getValue();
				safetyTeamOrgNm = TeamInfo.ORG_NAME_HEAD.getValue();
				break;
			case "1200":
				// 동국제강 - 포항
				safetyTeamOrgId = TeamInfo.ORG_ID_PO.getValue();
				safetyTeamOrgNm = TeamInfo.ORG_NAME_PO.getValue();
				break;
			case "1300":
				// 동국제강 - 인천
				safetyTeamOrgId = TeamInfo.ORG_ID_IN.getValue();
				safetyTeamOrgNm = TeamInfo.ORG_NAME_IN.getValue();
				break;
			case "1400":
				// 동국제강 - 신평
				safetyTeamOrgId = TeamInfo.ORG_ID_SIN.getValue();
				safetyTeamOrgNm = TeamInfo.ORG_NAME_SIN.getValue();
				break;
			case "1500":
				// 동국제강 - 당진
				safetyTeamOrgId = TeamInfo.ORG_ID_DANG.getValue();
				safetyTeamOrgNm = TeamInfo.ORG_NAME_DANG.getValue();
				break;
			case "1600":
				// 동국씨엠 - 부산
				safetyTeamOrgId = TeamInfo.ORG_ID_BU.getValue();
				safetyTeamOrgNm = TeamInfo.ORG_NAME_BU.getValue();
				break;
			case "1800":
				// 동국씨엠 DKW50149869 -> DKW50149789 / -> Luxteel솔루션팀 장준영 부장 / 김재익 차장
				safetyTeamOrgId = TeamInfo.ORG_ID_DO.getValue();
				safetyTeamOrgNm = TeamInfo.ORG_NAME_DO.getValue();
				break;
			}

			paramMap.put("safetyTeamOrgId", safetyTeamOrgId);
			paramMap.put("safetyTeamOrgNm", safetyTeamOrgNm);
			this.dao.update("proposal.updater", paramMap);
			
			/*String proposalSeq = (String) paramMap.get("proposalSeq");
			long seq =  Long.parseLong(proposalSeq);

			log.debug("#### seq: {}", seq);*/

			if (images != null && images.length > 0) {
				 
 				paramMap.put("typeCd", "10");
				dao.delete("proposal.deleteImage", paramMap);
								
				List<Map<String, Object>> imageList = this.fileService.uploadImages(images);
				for (Map<String, Object> map : imageList) {
					map.put("proposalSeq", paramMap.get("proposalSeq"));
					map.put("typeCd", "10");
					map.put("userId", paramMap.get("userId"));

					dao.insert("proposal.registerImage", map);
				}
			}

			if(paramMap.containsKey("removeAttechFiles") && 
					(!paramMap.getOrDefault("removeAttechFiles", "").equals(""))) {
					List<Integer> numList = new ArrayList<Integer>();
					String[] splitStr = paramMap.get("removeAttechFiles").toString().split(",");
					for(int i=0; i<splitStr.length; i++){
						numList.add(Integer.parseInt(splitStr[i]));
					}
					
					Map<String, Object> paramList = new HashMap<>();
					paramList.put("proposalSeq", paramMap.get("proposalSeq"));
					paramList.put("removeAttechFiles", numList);
					this.dao.delete("proposal.deleterAttechFiles", paramList);
				
			}

			if (newAttechFiles != null && newAttechFiles.length > 0) {
				List<Map<String, Object>> fileList = this.fileService.uploadFiles(newAttechFiles);
				for (Map<String, Object> map : fileList) {
					map.put("proposalSeq", paramMap.get("proposalSeq"));
					map.put("typeCd", "30");
					map.put("userId", paramMap.get("userId"));
					map.put("isAddFile", true);

					dao.insert("proposal.registerImage", map);
				}
			}
			
			boolean isAction = "Y".equals((String) paramMap.get("selfActionYn"));
			if (isAction) {
				if (actionImages != null && actionImages.length > 0) {
					
					paramMap.put("typeCd", "20");
					dao.delete("proposal.deleteImage", paramMap);
					
					
					List<Map<String, Object>> imageList = this.fileService.uploadImages(actionImages);
					for (Map<String, Object> map : imageList) {
						map.put("proposalSeq",  paramMap.get("proposalSeq"));
						map.put("typeCd", "20");
						map.put("userId", paramMap.get("userId"));

						this.dao.insert("proposal.registerImage", map);
					}
				}
			}
		}
		
		

	// 신고 현황 > 진행스텝 현황 조회
	@Override
	public Map<String, Object> getStepStatus(Map<String, Object> paramMap) throws BizException {
		return dao.selectOne("proposal.getStepStatus", paramMap);
	}

	// 신고 현황 > 목록 조회
	@Override
	public List<Map<String, Object>> getList(Map<String, Object> paramMap) throws BizException {
		return dao.selectList("proposal.getList", paramMap);
	}

	// 신고 현황 > 목록 조회(COUNT)
	@Override
	public int getListTotalCount(Map<String, Object> paramMap) throws BizException {
		return dao.selectOne("proposal.getListTotalCount", paramMap);
	}

	// 신고 현황 > 상세 팝업 > 상세 정보 조회
	@Override
	public Map<String, Object> getDetail(Map<String, Object> paramMap) throws BizException {
		Map<String, Object> detail = dao.selectOne("proposal.getDetail", paramMap);
		detail.put("images", this.dao.selectList("proposal.getImages", paramMap));
		return detail;
	}

	// 신고 현황 > 상세 팝업 > 종아요 및 댓글 개수
	@Override
	public Map<String, Object> getDetailCnts(Map<String, Object> paramMap) throws BizException {
		Map<String, Object> detailCnts = dao.selectOne("proposal.getDetailCnts", paramMap);
		return detailCnts;
	}

	// 신고 현황 > 상세 팝업 > 댓글 리스트
	@Override
	public List<Map<String, Object>> getCommentList(Map<String, Object> paramMap) throws BizException {
		List<Map<String, Object>> getCommentList = dao.selectList("proposal.getCommentList", paramMap);

		for (int i = 0; i < getCommentList.size(); i++) {

			// String commentSeq
			String commentSeq = String.valueOf(getCommentList.get(i).get("commentSeq"));

			// 댓글의 이미지 리스트
			getCommentList.get(i).put("commentFiles", this.dao.selectList("proposal.getCommentFiles", commentSeq));

			// 대댓글 개수
			int replyCnt = dao.selectOne("proposal.getReplyCnt", commentSeq);
			getCommentList.get(i).put("replyCnt", replyCnt);

			// 신고 현황 > 상세 팝업 > 대댓글 리스트
			List<Map<String, Object>> getReplyList = dao.selectList("proposal.getReplyList", commentSeq);

			// 대댓글의 이미지 리스트
			for (int j = 0; j < getReplyList.size(); j++) {

				// String replySeq
				String replySeq = String.valueOf(getReplyList.get(j).get("replySeq"));
				// 대댓글 이미지 리스트
				getReplyList.get(j).put("replyFiles", this.dao.selectList("proposal.getReplyFiles", replySeq));

			}
			getCommentList.get(i).put("getReplyList", getReplyList);

		}
		return getCommentList;
	}

	// 신고 현황 > 상세 팝업 > 신고 건별 이미지 조회
	@Override
	public List<Map<String, Object>> getImages(Map<String, Object> paramMap) throws BizException {
		return dao.selectList("proposal.getImages", paramMap);
	}

	// 신고 현황 > 상세 팝업 > 신고 철회
	@Override
	public void withdraw(Map<String, Object> paramMap) throws BizException {
		dao.update("proposal.withdraw", paramMap);
		this.insertProposalStatusHistory(Long.valueOf(paramMap.get("proposalSeq").toString()),
				(String) paramMap.get("statusCd"), "0900");
	}

	// 신고 현황 > 상세 팝업 > 미승인
	@Override
	public void refuse(Map<String, Object> paramMap) throws BizException {
		this.dao.update("proposal.refuse", paramMap);
		this.insertProposalStatusHistory(Long.valueOf(paramMap.get("proposalSeq").toString()),
				(String) paramMap.get("statusCd"), "0910");

		// 미승인 메일 발송
		try {
			Map<String, Object> detail = this.dao.selectOne("proposal.getDetail", paramMap);

			Map<String, Object> param = new HashMap<>();
			param.put("sysDivCd", "SPS");
			param.put("userId", (String) detail.get("userId"));
			param.put("email", (String) detail.get("email"));
			param.put("notiTypeCd", "MAIL");
			param.put("refusalReason", (String) detail.get("refusalReason"));

			String link = "";
			try {
				link = "https://she.dongkuk.com/home/" + EncryptUtil.get3DESEncrypt((String) param.get("userId"));
			} catch (Exception e) {
				log.error(
						"                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    발송 중 오류 발생. 자동 로그인 링크 생성 오류 발생.",
						e);
			}
			param.put("link", link);

			// 이메일 발송
			this.sendRefusedEmail(param);
			// 챗봇 발송
			param.put("refusedEmail", "Y");
			param.put("empNo", (String) detail.get("empNo"));
			this.sendMessageBotApi(param, "disapproval");

		} catch (Exception e) {
			log.error("메일 발송 중 오류 발생.", e);
		}
	}

	// 신고 현황 > 상세 팝업 > 조치부서 배정
	@Override
	public void updateActionOrg(Map<String, Object> paramMap) throws BizException {
		dao.update("proposal.updateActionOrg", paramMap);
		this.insertProposalStatusHistory(Long.valueOf(paramMap.get("proposalSeq").toString()), "0200", "0300");
	}

	// 신고 현황 > 상세 팝업 > 조치자 배정
	@Override
	public void updateActionUser(Map<String, Object> paramMap) throws BizException {
		dao.update("proposal.updateActionUser", paramMap);
		dao.insert("proposal.insertActionUserHistory", paramMap);
		this.insertProposalStatusHistory(Long.valueOf(paramMap.get("proposalSeq").toString()), "0300", "0400");

		// 23.02.23.sujeong 메일 발송
		// 완료 메일/챗봇 발송
		try {
			Map<String, Object> detail = dao.selectOne("proposal.getDetail", paramMap);

			Map<String, Object> param = new HashMap<>();
			param.put("sysDivCd", "SPS");
			param.put("userId", (String) detail.get("userId"));
			param.put("email", (String) detail.get("email"));
			param.put("notiTypeCd", "MAIL");
			param.put("refusalReason", (String) detail.get("refusalReason"));
			param.put("title", "안전신문고 조치자로 지정되었습니다.");

			String link = "";
			try {
				link = "https://she.dongkuk.com/home/" + EncryptUtil.get3DESEncrypt((String) param.get("userId"));
			} catch (Exception e) {
				log.error("메일 발송 중 오류 발생. 자동 로그인 링크 생성 오류 발생.", e);
			}
			param.put("link", link);

			// 조치자에게 이메일 발송
			this.sendCompleteEmail(param, "actionUser");
			// 챗봇 발송
			param.put("refusedEmail", "N");
			param.put("empNo", (String) detail.get("empNo"));
			this.sendMessageBotApi(param, "actionUser");

		} catch (Exception e) {
			log.error("메일 발송 중 오류 발생.", e);
		}

	}

	// 신고 현황 > 상세 팝업 > 조치부서 재배정(0400 -> 0200)
	@Override
	public void updateReassignActionOrg(Map<String, Object> paramMap) throws BizException {
		this.dao.update("proposal.updateReassignActionOrg", paramMap);
		this.insertProposalStatusHistory(Long.valueOf(paramMap.get("proposalSeq").toString()), "0400", "0200");
	}

	// 조치내용 등록
	@Override
	public void updateActionDetail(Map<String, Object> paramMap, MultipartFile[] images) throws BizException {
		dao.update("proposal.updateActionDetail", paramMap);

		if (images != null && images.length > 0) {
			Map<String, Object> deleteParam = new HashMap<>();
			deleteParam.put("proposalSeq", paramMap.get("proposalSeq"));
			deleteParam.put("typeCd", "20");
			dao.delete("proposal.deleteImage", deleteParam);

			List<Map<String, Object>> imageList = this.fileService.uploadImages(images);
			for (Map<String, Object> map : imageList) {
				map.put("proposalSeq", paramMap.get("proposalSeq"));
				map.put("typeCd", "20");
				map.put("userId", paramMap.get("userId"));

				dao.insert("proposal.registerImage", map);
			}
		}

		this.insertProposalStatusHistory(Long.valueOf(paramMap.get("proposalSeq").toString()), "0400", "0500");
	}

	// 조치부서 팀장 승인
	@Override
	public void updateActionOrgApproved(Map<String, Object> paramMap) throws BizException {
		dao.update("proposal.updateActionOrgApproved", paramMap);
		this.insertProposalStatusHistory(Long.valueOf(paramMap.get("proposalSeq").toString()), "0500", "0600");
	}

	// 안전환경팀 승인
	@Override
	public void updateToComplete(Map<String, Object> paramMap) throws BizException {
		Long proposalSeq = Long.valueOf(paramMap.get("proposalSeq").toString());

		Map<String, Object> detail = this.dao.selectOne("proposal.getDetail", paramMap);

		Map<String, Object> completeMap = new HashMap<>();
		completeMap.put("proposalSeq", proposalSeq);
		completeMap.put("selfActionYn", detail.get("selfActionYn"));

		this.dao.update("proposal.updateToComplete", completeMap);
		this.insertProposalStatusHistory(proposalSeq, "Y".equals(detail.get("selfActionYn")) ? "0200" : "0600", "0700");

		// 완료 메일/챗봇 발송
		try {

			Map<String, Object> param = new HashMap<>();
			param.put("sysDivCd", "SPS");
			param.put("userId", (String) detail.get("userId"));
			param.put("email", (String) detail.get("email"));
			param.put("notiTypeCd", "MAIL");
			param.put("refusalReason", (String) detail.get("refusalReason"));
			param.put("title", "안전신문고 신고건에 대한 조치가 완료되었습니다.");

			String link = "";
			try {
				link = "https://she.dongkuk.com/home/" + EncryptUtil.get3DESEncrypt((String) param.get("userId"));
			} catch (Exception e) {
				log.error("메일 발송 중 오류 발생. 자동 로그인 링크 생성 오류 발생.", e);
			}
			param.put("link", link);

			// 이메일 발송
			this.sendCompleteEmail(param, "approval");
			// 챗봇 발송
			param.put("refusedEmail", "N");
			param.put("empNo", (String) detail.get("empNo"));
			this.sendMessageBotApi(param, "approval");

		} catch (Exception e) {
			log.error("메일 발송 중 오류 발생.", e);
		}
	}

	// 완료 이메일 전송 +23.02.23.sujeong 조치자에게 이메일 발송
	private void sendCompleteEmail(Map<String, Object> param, String state) throws BizException {

		String content = "";

		if (state.equals("actionUser")) {

			content += "<html>";
			content += "   <body>";
			content += "      <div style=\"padding-left:20px;\">";
			content += "         <span>안녕하십니까 안전신문고 조치자로 지정되었습니다..</span>";
			content += "         <br>";
			content += "         <br>";
			content += "		 <span>조치내용은 안전신문고 시스템을 통해 확인이 가능합니다.</span>";
			content += "         <br>";
			content += "         <br>";
			content += "         <span>접속방법 : Iris ▶ My 시스템 ▶ 안전환경플랫폼 ▶ 안전신문고</span>";
			content += "         <br>";
			content += "         <br>";
			content += "         <span>문의사항 : 안전환경팀 및 안전환경기획팀</span>";
			content += "         <br>";
			content += "         <br>";
			content += "         <span><a href=" + ((String) param.get("link"))
					+ " target=\"_blank\">(안전신문고 바로가기)</a></span>";
			content += "         <br>";
			content += "      </div>";
			content += "   </body>";
			content += "</html>";

		} else {

			content += "<html>";
			content += "   <body>";
			content += "      <div style=\"padding-left:20px;\">";
			content += "         <span>안전신문고를 통한 신고에 감사드립니다.</span>";
			content += "         <br>";
			content += "         <br>";
			content += "         <span>해당 신고에 대한 조치가 완료되었습니다.</span>";
			content += "         <br>";
			content += "         <br>";
			content += "		 <span>조치내용은 안전신문고 시스템을 통해 확인이 가능합니다.</span>";
			content += "         <br>";
			content += "         <br>";
			content += "         <span>접속방법 : Iris ▶ My 시스템 ▶ 안전환경플랫폼 ▶ 안전신문고</span>";
			content += "         <br>";
			content += "         <br>";
			content += "         <span>문의사항 : 안전환경팀 및 안전환경기획팀</span>";
			content += "         <br>";
			content += "         <br>";
			content += "         <span><a href=" + ((String) param.get("link"))
					+ " target=\"_blank\">(안전신문고 바로가기)</a></span>";
			content += "         <br>";
			content += "      </div>";
			content += "   </body>";
			content += "</html>";
		}

		param.put("content", content);
		this.mainDao.insert("proposal.insertNoti", param);
	}

	// 미승인 이메일 전송
	private void sendRefusedEmail(Map<String, Object> param) throws BizException {
		String link = "";
		try {
			link = "https://she.dongkuk.com/home/" + EncryptUtil.get3DESEncrypt((String) param.get("userId"));
		} catch (Exception e) {
			log.error("메일 발송 중 오류 발생. 자동 로그인 링크 생성 오류 발생.", e);
		}

		String content = "";
		content += "<html>";
		content += "   <body>";
		content += "      <div style=\"padding-left:20px;\">";
		content += "         <span>안전신문고를 통한 신고에 감사드립니다.</span>";
		content += "         <br>";
		content += "         <br>";
		content += "         <span>해당 신고가 미승인되었습니다.</span>";
		content += "         <br>";
		content += "         <br>";
		content += "         <span>미승인 사유: " + ((String) param.get("refusalReason")) + "</span>";
		content += "         <br>";
		content += "         <br>";
		content += "         <span>접속방법 : Iris ▶ My 시스템 ▶ 안전환경플랫폼 ▶ 안전신문고</span>";
		content += "         <br>";
		content += "         <br>";
		content += "         <span>문의사항 : 안전환경팀 및 안전환경기획팀</span>";
		content += "         <br>";
		content += "         <br>";
		content += "         <span><a href=" + link + " target=\"_blank\">(안전신문고 바로가기)</a></span>";
		content += "         <br>";
		content += "      </div>";
		content += "   </body>";
		content += "</html>";

		param.put("title", "안전신문고 신고건이 미승인되었습니다.");
		param.put("content", content);

		this.mainDao.insert("proposal.insertNoti", param);
	}

	// 23.02.23.sujeong 조치자에게 이메일 발송
	private void sendMessageBotApi(Map<String, Object> param, String state) throws UnsupportedEncodingException {
		// 파싱한 데이터를 저장할 변수
		String result = "";

		// 메세지봇 전송
		StringBuilder params = new StringBuilder();
		params.append("serviceType=SAFE");
		String message = "";
		String linkText = URLEncoder.encode("안전신문고 조치안내", "UTF-8");

		if (state.equals("actionUser")) {
			message = URLEncoder.encode("안전신문고 조치자로 배정되었습니다.", "UTF-8");
		} else {

			if (param.get("refusedEmail").equals("Y")) {
				message = URLEncoder.encode("안전신문고에 대한 조치가 미승인되었습니다.", "UTF-8");
			} else {
				message = URLEncoder.encode("안전신문고에 대한 조치가 완료되었습니다.", "UTF-8");
			}
		}

		params.append("&msg=" + message);
		params.append("&uid=" + param.get("empNo"));
		params.append("&link=" + param.get("link"));
		params.append("&linkText=" + linkText);

		String str = params.toString();

		try {
			URL url = null;
			if ("prd".equals(SYS_DIV)) {
				// 운영
				url = new URL("https://iris.dongkuk.com/covicore/api/sendMessageBot.do?" + params);
			} else {
				// 개발
				url = new URL("https://irisdev.dongkuk.com/covicore/api/sendMessageBot.do?" + str);
			}
			BufferedReader bf;
			StringBuilder sb = new StringBuilder();
			String line;

			bf = new BufferedReader(new InputStreamReader(url.openStream(), "UTF-8"));
			while ((line = bf.readLine()) != null) {
				sb.append(line);
			}

			ObjectMapper mapper = new ObjectMapper();
			Map resultMap = mapper.readValue(sb.toString(), Map.class);
			result = (String) resultMap.get("resultCode");

			log.debug("#### 메세지봇resultCode:" + result);

		} catch (Exception e) {
			log.error("메세지봇 발송 중 오류 발생.", e);
			e.printStackTrace();
		}
	}

	@Override
	public void deleteProposal(Map<String, Object> paramMap) throws BizException {
		this.dao.update("proposal.deleteProposal", paramMap);
		this.dao.update("proposal.deleteProposalImage", paramMap);
		this.dao.update("proposal.deleteProposalStatusHistory", paramMap);
		this.dao.update("proposal.deleteProposalActionUserHistory", paramMap);
	}

	private void insertProposalStatusHistory(long proposalSeq, String beforeStatusCd, String afterStatusCd)
			throws BizException {
		Map<String, Object> paramMap = new HashMap<>();
		paramMap.put("proposalSeq", proposalSeq);
		paramMap.put("beforeStatusCd", beforeStatusCd);
		paramMap.put("afterStatusCd", afterStatusCd);
		dao.insert("proposal.insertProposalStatusHistory", paramMap);
	}

	// 사업장 신고현황 통계
	@Override
	public Map<String, Object> getWorkAreaStepStatus(Map<String, Object> paramMap) throws BizException {
		Map<String, Object> returnMap = new HashMap<>();
		returnMap.put("status1", this.dao.selectList("proposal.getWorkAreaStepStatusTotal", paramMap));
		returnMap.put("status2", this.dao.selectList("proposal.getWorkAreaStepStatusByPlace1Cd", paramMap));
		return returnMap;
	}

	// 사업장 신고현황 통계 > 공장별 상세 화면 > 담당 부서별 진행현황
	@Override
	public List<Map<String, Object>> getOrgStepStatusByPlace1Cd(Map<String, Object> paramMap) throws BizException {
		return this.dao.selectList("proposal.getOrgStepStatusByPlace1Cd", paramMap);
	}

	//다운로드 첨부파일 조회
	@Override
	public Map<String, Object> downloadAttechFile(Map<String, Object> paramMap) throws BizException {
		
		List<Map<String, Object>> list = this.dao.selectList("proposal.getImages", paramMap);
		Map<String, Object> fileMap = new HashMap<>();
		for (Map<String, Object> map: list) {
			if(!map.get("typeCd").toString().equals("30")) continue;
			if(map.get("orderNo").toString().equals(paramMap.get("orderNo").toString())) fileMap = map;
		};
		
		return fileMap;
	}
}
