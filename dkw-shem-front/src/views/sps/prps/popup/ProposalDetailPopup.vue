<!-- 신고내용 상세 팝업 -->

<script>
import { SessionUtil } from '@/utils/sessionUtil.js';

import OrgPopup from '@/views/sps/prps/popup/OrgPopup';
import ActionUserPopup from '@/views/sps/prps/popup/ActionUserPopup';
import RefusalReasonPopup from '@/views/sps/prps/popup/RefusalReasonPopup';

import imageCompression from 'browser-image-compression';
import InputText from 'primevue/inputtext';


export default {
	components: {
		OrgPopup,
		ActionUserPopup,
		RefusalReasonPopup,
	},
	props: {
		proposalSeq: {
			type: Number,
			required: true,
		},
		currentPage: {
			type: Number,
			required: true,
		},
	},
	emits: ['close'],
	data() {
		return {
			isBind: false,
			item: null,
			itemCnt: null,
			commentList: [],

			ui: {
				isOrgPopupOpen: false,
				isOrgPersonPopupOpen: false,
				isRefusalReasonPopupOpen: false,
			},
			orgPopup: { upOrgId: '', upOrgNm: '' },


			showYn: false,
			commentInfo: {
				commentTxt: '',
				replyTxt: '',

				updateCommentTxt: '',
				updateReplyTxt: '',
			},

			commentImageData: "",
			replyImageData: "",
			commentImgviewYn: false,
			replyImgviewYn: false,


			//댓글 수정 이미지
			updateCommentImgviewYn: false,
			updateReplyImgviewYn: false,


			commentFileYn: false,
			replyFileYn: false,

			commentFile: '',
			replyFile: '',

			commentImages: '',
			replyImages: '',

			originalImg: '',
			resizedImg: '',

			selected: undefined,
			fileName: '',

			//댓글 수정시 
			updateSelected: undefined,

			//댓글 및 답글 수정이미지 
			updateReplyImages: '',
			updateCommentImages: '',

			updateCommentImageData: '',
			updateReplyImageData: '',

			//씨엠 품질기획팀 담당자인지
			adminEmpno : ['12030035','12060016','41210031'],
			limtPrpsTypeCd : ['50','60','70'],  // 업무혁신,품질개선,원가절감 - 관리직만 선택 가능
			isQualityAdminFlag : false,
			islimtPrpsTypeCdFlag : false,
		};
	},
	computed: {
		userInfo() {
			return SessionUtil.getUserInfo();
		},
		// 로그인 유저가 본사 안전환경기획팀인지 여부
		isSafetyEnvHeadTeam() {
			return this.userInfo.isSafetyEnvHeadTeam;
		},
		// 로그인 유저가 해당 사업자의 안전환경팀인지 여부
		isSafetyEnvTeam() {
			return (
				this.userInfo.isSafetyEnvTeam &&
				this.userInfo.safetyEnvTeamPlace1Cds.includes(this.item.place1Cd)
			);
		},

	},
	mounted() {
		this.getDetail();
	},
	methods: {

		// 제한되는 신고유형인지
		isLimtPrpsTypeCd(){
			if(this.limtPrpsTypeCd.includes(this.item.prpsTypeCd)){
				this.islimtPrpsTypeCdFlag = true;
			}
			return this.islimtPrpsTypeCdFlag;
		},
		// 로그인 유저가 품질기획팀인지
		isQualityAdmin(empno){
			if(this.adminEmpno.includes(empno)){
				this.isQualityAdminFlag = true;
			}else {
				this.isQualityAdminFlag = false;
			};
			return this.isQualityAdmin;
			
		},
		// 신고 상세 조회
		async getDetail() {

			/*this.selected = undefined;
			this.updateSelected = undefined;*/
			
			const p = {
				proposalSeq: this.proposalSeq,
				userId: this.userInfo.userId
			};
			await this.doPost('/sps/api/proposal/getDetail.sp', p).then(
				(response) => {
					this.isQualityAdmin(this.userInfo.empNo); 
					
					if (response.data.rtnCd === '00') {
						this.item = response.data.rtnData.detail;
						this.itemCnt = response.data.rtnData.detailCnts;
						this.commentList = response.data.rtnData.commentList;


					} else {
						this.alert(response.data.rtnMsg);
					}
				},
				(error) => {
					if (error.response?.data?.rtnMsg) {
						this.alert(error.response.data.rtnMsg);
					}
				},
			);
		},
		// 신고 철회
		withdraw() {
			const b = confirm('해당 신고를 철회하시겠습니까?');
			if (!b) return;

			const p = {
				proposalSeq: this.item.proposalSeq,
				statusCd: this.item.statusCd,
			};
			this.doPost('/sps/api/proposal/withdraw.sp', p).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						this.alert('해당 신고가 철회되었습니다.');
						this.close();
					} else {
						this.alert(response.data.rtnMsg);
					}
				},
				(error) => {
					if (error.response?.data?.rtnMsg) {
						this.alert(error.response.data.rtnMsg);
					}
				},
			);
		},
		// 미승인
		refuse(refusalReason) {
			const b = confirm('미승인하시겠습니까?');
			if (!b) return;

			const p = {
				proposalSeq: this.item.proposalSeq,
				statusCd: this.item.statusCd,
				refusalReason,
			};
			this.doPost('/sps/api/proposal/refuse.sp', p).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						this.alert('미승인되었습니다.');
						this.close();
					} else {
						this.alert(response.data.rtnMsg);
					}
				},
				(error) => {
					if (error.response?.data?.rtnMsg) {
						this.alert(error.response.data.rtnMsg);
					}
				},
			);
		},
		// 삭제
		deleteProposal() {
			const b = confirm('신고건을 영구 삭제하시겠습니까?');
			if (!b) return;

			const p = {
				proposalSeq: this.item.proposalSeq,
			};
			this.doPost('/sps/api/proposal/deleteProposal.sp', p).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						this.alert('삭제되었습니다.');
						this.close();
					} else {
						this.alert(response.data.rtnMsg);
					}
				},
				(error) => {
					if (error.response?.data?.rtnMsg) {
						this.alert(error.response.data.rtnMsg);
					}
				},
			);
		},

		updateProposal(proposalSeq) { 
		 
			const b = confirm('신고건을 수정하시겠습니까?');
			if (!b) return;
 
 			this.$router.push({
				name: 'ProposalUpdater',
				params: { proposalSeq },
			});
			
		},
		
		// 조치부서 선택
		async updateActionOrg(list) {


			//alert(JSON.stringify (list))
			//const orgId = list[0].upOrgId;
			//const orgNm = list[0].upOrgNm;

			const orgId = list[0].orgId;
			const orgNm = list[0].orgNm;


			const b = confirm(`조치부서를 "${orgNm}"으로 배정하시겠습니까?`);
			if (!b) return;

			const p = {
				proposalSeq: this.item.proposalSeq,
				actionOrgId: orgId,
				actionOrgNm: orgNm,
			};

			await this.doPost('/sps/api/proposal/updateActionOrg.sp', p).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						this.alert(`조치부서가 "${orgNm}"으로 배정되었습니다.`);
						this.getDetail();
					} else {
						this.alert(response.data.rtnMsg);
					}
				},
				(error) => {
					if (error.response?.data?.rtnMsg) {
						this.alert(error.response.data.rtnMsg);
					}
				},
			);
		},
		// 조치자 선택
		async updateActionUser(user) {
			// console.log(user);
			const userId = user.userId;
			const userNm = user.userNm;
			const b = confirm(`조치자를 "${userNm}"으로 배정하시겠습니까?`);
			if (!b) return;

			const p = {
				proposalSeq: this.item.proposalSeq,
				actionUserId: userId,
				actionUserNm: userNm,
			};

			await this.doPost('/sps/api/proposal/updateActionUser.sp', p).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						this.alert(`조치자가 "${userNm}"으로 배정되었습니다.`);
						this.getDetail();
					} else {
						this.alert(response.data.rtnMsg);
					}
				},
				(error) => {
					if (error.response?.data?.rtnMsg) {
						this.alert(error.response.data.rtnMsg);
					}
				},
			);
		},
		openOrgPopup() {
			// 0001	본사
			// 1200	포항공장
			// 1300	인천공장
			// 1400	신평공장
			// 1500	당진공장
			// 1600	부산공장
			// 1800	도성센터


			const place1Cd = this.item.place1Cd;
			console.log('place1Cd',place1Cd);
			console.log('this.isSafetyEnvHeadTeam1',this.isSafetyEnvHeadTeam);
			if (place1Cd === '0001' || this.isSafetyEnvHeadTeam) {
				console.log('this.isSafetyEnvHeadTeam',this.isSafetyEnvHeadTeam);
				if (this.userInfo.comOrgId == 'DKW') {
					this.orgPopup.upOrgId = 'DKW';
					this.orgPopup.upOrgNm = '동국씨엠';
				} else {
					this.orgPopup.upOrgId = 'DKS';
					this.orgPopup.upOrgNm = '동국제강';
				}

				/*
				if (place1Cd === '0001' || this.isSafetyEnvHeadTeam) {
						this.orgPopup.upOrgId = 'DKSM';
					this.orgPopup.upOrgNm = '관리직';
				} else if (place1Cd === '1200' || place1Cd === '1400') {
					this.orgPopup.upOrgId = 'DKS50118164';
					this.orgPopup.upOrgNm = '포항공장';
				} else if (place1Cd === '1300') {
					this.orgPopup.upOrgId = 'DKS50106489';
					this.orgPopup.upOrgNm = '인천공장';
					// } else if (place1Cd === '1400') {
					// 	this.orgPopup.upOrgId = 'DKS10005135';
					// 	this.orgPopup.upOrgNm = '신평공장';
				} else if (place1Cd === '1500' || place1Cd === '1800') {
					this.orgPopup.upOrgId = 'DKS50118165';
					this.orgPopup.upOrgNm = '당진공장';
				} else if (place1Cd === '1600') {
					this.orgPopup.upOrgId = 'DKS50106494';
					this.orgPopup.upOrgNm = '부산공장';
					// } else if (place1Cd === '1800') {
					// 	this.orgPopup.upOrgId = 'DKS50149869';
					// 	this.orgPopup.upOrgNm = '도성센터';
				}
				 */



				this.ui.isOrgPopupOpen = true;
			}
		},
		getContent(s) {
			return s.split('\n').join('<br>');
		},
		// 팝업 닫기
		close() {
			this.$emit('close',this.currentPage);
		},


		//댓글 등록 및 수정
		async registerComment(str, seq) {
			//if (!this.validateForm()) return;

			const b = confirm('등록하시겠습니까?');

			if (!b) return;


			// 이미지 사이즈/용량 줄임
			const options = {
				maxSizeMB: 1,
				maxWidthOrHeight: 1600,
				useWebWorker: true,
			};

			const formData = new FormData();
			//formData.append('files', this.commentFile);


			//등록
			if (str == 'r') {

				//등록
				if (!this.commentInfo.commentTxt) {
					alert("내용을 입력해주세요.")
					return false;
				}

				if (this.commentImages != '') {
					formData.append('images', await imageCompression(this.commentImages, options));
				}

				//신고 시퀀스 
				formData.append('proposalSeq', seq);
				formData.append('commentTxt', this.commentInfo.commentTxt);

				await this.doPostForm('/sps/api/proposal/registerComment.sp', formData).then(
					(response) => {
						if (response.data.rtnCd === '00') {
							this.alert('등록되었습니다.');
							//댓글 내용 초기화
							this.resetCommentContents();
							this.selected = undefined;

						} else {
							this.alert(response.data.rtnMsg);
						}

						this.getDetail();
					},
				);
			} else {
				//수정

				if (!this.commentInfo.updateCommentTxt) {
					alert("내용을 입력해주세요.")
					return false;
				}



				if (this.updateCommentImages != '') {
					formData.append('images', await imageCompression(this.updateCommentImages, options));
				}

				//댓글 시퀀스 
				formData.append('proposalSeq', this.proposalSeq);
				formData.append('commentSeq', seq);
				formData.append('commentTxt', this.commentInfo.updateCommentTxt);

				await this.doPostForm('/sps/api/proposal/updateComment.sp', formData).then(
					(response) => {
						if (response.data.rtnCd === '00') {
							this.alert('등록되었습니다.');
							//댓글 내용 초기화
							this.resetCommentContents();
							this.updateSelected = undefined;

						} else {
							this.alert(response.data.rtnMsg);
						}

						this.getDetail();
					},
				);
			}

		},



		//답글 등록 
		async registerReply(str, seq) {


			//if (!this.validateForm()) return;
			const b = confirm('등록하시겠습니까?');
			if (!b) return;

			// 이미지 사이즈/용량 줄임
			const options = {
				maxSizeMB: 1,
				maxWidthOrHeight: 1600,
				useWebWorker: true,
			};

			const formData = new FormData();
			//formData.append('files', this.replyFile);

			//등록
			if (str == 'r') {
				//등록
				if (!this.commentInfo.replyTxt) {
					alert("내용을 입력해주세요.")
					return false;
				}

				if (this.replyImages != '') {
					formData.append('images', await imageCompression(this.replyImages, options));
				}

				formData.append('replyTxt', this.commentInfo.replyTxt);
				formData.append('commentSeq', seq);
				formData.append('proposalSeq', this.proposalSeq);

				await this.doPostForm('/sps/api/proposal/registerReply.sp', formData).then(
					(response) => {
						if (response.data.rtnCd === '00') {
							this.alert('등록되었습니다.');

							this.resetReplyContents();
							this.selected = undefined;

						} else {
							this.alert(response.data.rtnMsg);
						}

						this.getDetail();
					},
				);


			} else {
				//수정
				if (!this.commentInfo.updateReplyTxt) {
					alert("내용을 입력해주세요.")
					return false;
				}

				if (this.updateReplyImages != '') {
					formData.append('images', await imageCompression(this.updateReplyImages, options));
				}
				formData.append('replyTxt', this.commentInfo.updateReplyTxt);
				formData.append('replySeq', seq);
				formData.append('proposalSeq', this.proposalSeq);


				await this.doPostForm('/sps/api/proposal/updateReply.sp', formData).then(
					(response) => {
						if (response.data.rtnCd === '00') {
							this.alert('등록되었습니다.');

							this.resetReplyContents();
							this.updateSelected = undefined;

						} else {
							this.alert(response.data.rtnMsg);
						}

						this.getDetail();
					},
				);
			}

		},


		validateForm() {
			const p = this.commentInfo;
			let b = true;
			if (!p.commentTxt) {
				this.alert('댓글을 입력해주세요');
				b = false;
			}
		},

		//내용 초기화
		resetReplyContents() {
			this.commentInfo.replyTxt = "";
			this.commentInfo.updateReplyTxt = "";
			this.replyImages = '';
			this.replyImageData = '';
			this.replyImgviewYn = false;

			this.replyFile = '';
			this.fileName = '';
			this.replyFileYn = false;

			//답글 수정시
			this.updateReplyImages = '';
			this.updateReplyImageData = '';
			this.updateReplyImgviewYn = false;
		},

		resetCommentContents() {
			this.commentInfo.commentTxt = "";
			this.commentInfo.updateCommentTxt = "";
			this.commentImages = '';
			this.commentImageData = '';
			this.commentImgviewYn = false;

			this.commentFile = '';
			this.fileName = '';
			this.commentFileYn = false;

			//댓글 수정시
			this.updateCommentImages = '';
			this.updateCommentImageData = '';
			this.updateCommentImgviewYn = false;
		},
		//답글 추가
		addReply(commentSeq) {

			this.resetReplyContents();

			if (this.selected == undefined || this.selected != commentSeq) {
				this.selected = commentSeq;
			} else {
				this.selected = undefined;
			}

			//댓글 수정 
			this.updateSelected = undefined;
		},


		//파일 변경
		changeFiles(event, str, state, registUpdate) {

			const file = event.target.files[0];
			if (file == undefined) {
				removeFiles(str, state);
				return false;
			}


			if (state == 'i') {
				if (file && file.type.match(/^image\/(png|jpeg)$/)) {

					if (str == 'c') {

						if (registUpdate == 'r') {
							//등록일 경우 
							this.commentImages = file;
							this.commentImageData = window.URL.createObjectURL(file);
							this.commentImgviewYn = true;
						} else if (registUpdate == 'u') {

							//수정일 경우
							this.updateCommentImgviewYn = true;
							this.updateCommentImages = file;
							this.updateCommentImageData = window.URL.createObjectURL(file);
						}

					} else {

						if (registUpdate == 'r') {
							//등록일 경우 
							this.replyImages = file;
							this.replyImageData = window.URL.createObjectURL(file);
							this.replyImgviewYn = true;
						} else if (registUpdate == 'u') {
							//수정일 경우
							this.updateReplyImages = file;
							this.updateReplyImageData = window.URL.createObjectURL(file);
							this.updateReplyImgviewYn = true;
						}
					}

				} else {
					alert("이미지 파일을 등록해주세요.")
				}

			} else {

				if (str == 'c') {
					this.commentFile = file;
					this.commentFileYn = true;
				} else {
					this.replyFile = file;
					this.replyFileYn = true;
				}

				this.fileName = file.name;
			}
		},

		//이미지 삭제
		removeFiles(str, state, registUpdate) {

			if (state == 'i') {
				if (str == 'c') {

					if (registUpdate == 'r') {
						this.commentImages = '';
						this.commentImageData = '';
						this.commentImgviewYn = false;

					} else if (registUpdate == 'u') {

						//댓글 수정시
						this.updateCommentImages = '';
						this.updateCommentImageData = '';
						this.updateCommentImgviewYn = false;
					}
				} else {

					if (registUpdate == 'r') {
						this.replyImages = '';
						this.replyImageData = '';
						this.replyImgviewYn = false;
					} else if (registUpdate == 'u') {

						//답글 수정시
						this.updateReplyImages = '';
						this.updateReplyImageData = '';
						this.updateReplyImgviewYn = false;
					}
				}
			} else {
				//사용안함
				if (str == 'c') {
					this.commentFile = '';
					this.commentFileYn = false;
				} else {
					this.replyFile = '';
					this.replyFileYn = false;
				}
				this.fileName = '';
			}

		},

		//좋아요
		async addLike() {

			const params = {
				proposalSeq: this.proposalSeq,
				userId: this.userInfo.userId
			};

			//console.log(JSON.stringify(params))
			let flag = false;

			await this.doPost('/sps/api/proposal/addLike.sp', params).then(
				function (response) {
					if (response.data.rtnCd === '00') {
						if (response.data.rtnData.status == "성공") {
							alert("좋아요 완료되었습니다.");
						} else if (response.data.rtnData.status == 1) {
							const b = confirm('이미 좋아요를 눌렀습니다. 좋아요를 취소하시겠습니까?');
							if (b) {
								flag = true;
							} else {
								flag = false;
							}

						} else {
							alert("관리자에게 문의바랍니다.");
						}
					}
				},
				function (error) {
					console.log(error);
				},
			);

			if (flag) {
				this.deleteFeel(params);
			} else {

				this.getDetail();
			}
		},
		//좋아요 취소
		async deleteFeel(params) {
			await this.doPost('/sps/api/proposal/deleteFeel.sp', params).then(
				function (response) {
					if (response.data.rtnCd === '00') {
						if (response.data.rtnData.status == "성공") {
							alert("삭제가 완료되었습니다.");
						} else {
							alert("관리자에게 문의 바랍니다.");
						}
					}
				},
				function (error) {
					console.log(error);
				},
			);
			this.getDetail();
		},

		//댓글 삭제  
		async removeReply(seq, str) {
			const params = {
				seq: seq,
				str: str,
				userId: this.userInfo.userId
			};
			await this.doPost('/sps/api/proposal/deleteReply.sp', params).then(
				function (response) {
					if (response.data.rtnCd === '00') {
						if (response.data.rtnData.status == "성공") {
							alert("삭제가 완료되었습니다.");
						} else {
							alert("관리자에게 문의 바랍니다.");
						}
					}
				},
				function (error) {
					console.log(error);
				},
			);

			this.getDetail();
		},


		//수정 클릭시
		async updateReply(seq, str, comment, registUpdate) {

			if (this.updateSelected == undefined || this.updateSelected != seq) {
				this.updateSelected = seq;
			} else {
				this.updateSelected = undefined;
			}

			//댓글 수정 
			this.selected = undefined;
			//댓글
			if (str == 'comment') {

				//댓글 내용 
				this.commentInfo.updateCommentTxt = comment.commentContent

				//이미지 파일 여부
				if (comment.commentfiles != '') {
					this.updateCommentImgviewYn = true;
					this.commentImages = comment.commentfiles;
					//this.commentImageData = window.URL.createObjectURL(comment.commentfiles);
					this.commentImageData = '/she_files/sps/images/' + comment.commentfiles[0].serverFileNm;
					//`/she_files/sps/images/${file.serverFileNm}`

				} else {
					//댓글 수정시
					this.updateCommentImages = '';
					this.updateCommentImageData = '';
					this.updateCommentImgviewYn = false;
				}
			} else {

				//답글 내용
				this.commentInfo.updateReplyTxt = comment.replyContent;

				if (comment.replyfiles != '') {
					this.updateReplyImgviewYn = true;
					this.replyImages = comment.replyfiles;
					//this.replyImageData = window.URL.createObjectURL(comment.replyfiles);
					this.replyImageData = '/she_files/sps/images/' + comment.replyfiles[0].serverFileNm;

				} else {

					//답글 수정시
					this.updateReplyImages = '';
					this.updateReplyImageData = '';
					this.updateReplyImgviewYn = false;

				}



			}


		},

		//첨부파일 다운로드
		async downloadAttechFile(files) {

			this.doPost('/sps/api/proposal/downloadAttechFile.sp', files);
			
		}

	},
};
</script>

<style scoped>
.showY {
	display: block;
}

.showN {
	display: none;
}

.updateCommentY {
	display: block;
}

.updateCommentN {
	display: none;
}


.updateReplyY {
	display: block;
}

.updateReplyN {
	display: none;
}
</style>


<template>
	<div v-if="item != null" class="popup_wrap prpspops">
		<div class="popup_box center">
			<a href="#" class="popup_close" @click.prevent="close">
				<i class="pi pi-times" style="font-size: 24px"></i>
			</a>
			<div class="tit_c">신고내용@ </div>
			<div class="popup_cont">
				<table class="table_b" style="margin-bottom: 0px">
					<colgroup>
						<col width="105px" />
						<col width="110px" />
						<col width="105px" />
						<col width="110px" />
						<col width="105px" />
						<col width="110px" />
					</colgroup>
					<tbody>
						<tr>
							<th>등록일자</th>
							<td>{{ item.regDt }}</td>
							<th>진행상태</th>
							<td>{{ item.stepNm }}</td>
							<th>신고유형</th>
							<td>{{ item.prpsTypeNm }} </td>
						</tr>
						<tr>
							<th>신고자</th>
							<td colspan="5" class="report_table">
								{{ item.teamNm }} / {{ item.userNm }}
							</td>
						</tr>
						<tr>
							<th>제목</th>
							<td colspan="5" class="report_table">
								{{ item.title }}
							</td>
						</tr>
						<tr>
							<th>장소</th>
							<td colspan="5" class="report_table">
								{{ item.place1Nm }} / {{ item.place2Nm }} / {{ item.placeDetail }}
							</td>
						</tr>
						<tr>
							<th>제목</th>
							<td colspan="5" class="report_table">
								{{ item.title }}
							</td>
						</tr>
						<tr class="report_cont">
							<th>신고사항</th>
							<td colspan="5" class="report_table">
								<div style="height: 160px; overflow: auto" v-html="getContent(item.content)" />
							</td>
						</tr>
						<tr>
							<th>신고사진</th>
							<td colspan="5" class="report_table table_imgs"
								style="padding: 10px; max-height: 180px; overflow-y: auto">
								<template v-for="(image, i) in item.images">
									<PImage v-if="image.typeCd === '10'" :key="i"
										:src="`/she_files/sps/images/${image.serverFileNm}`" alt="사진" preview />
								</template>
							</td>
						</tr>
						<tr>
							<th>첨부파일</th>
							<td colspan="5" class="report_table"
								style="padding: 10px; max-height: 180px; overflow-y: auto">
								<template v-for="(image, i) in item.images">
									<i v-if="image.typeCd === '30' && image.deleteYn === 'N'" :key="i" class="pi pi-file">&nbsp; 
										<a :href="`/sps/api/proposal/public/downloadAttechFile.sp?id=${image.proposalSeq}-${image.orderNo}`" style="text-decoration: underline; font-size: small;">{{ image.originFileNm }}</a></i> &nbsp;
								</template>
							</td>
						</tr>
						<tr v-if="item.actionOrgId">
							<th>조치부서</th>
							<td colspan="5" class="report_table">
								{{ item.actionOrgNm }}
								<a v-if="item.actionOrgChangeBtnYn === 'Y'" href="#" class="report_view"
									style="margin-left: 10px" @click.prevent="openOrgPopup">
									조치부서 변경
								</a>
							</td>
						</tr>
						<tr v-if="item.actionUserId">
							<th>조치자</th>
							<td colspan="5" class="report_table">
								{{ item.actionUserNm }}
								<a v-if="item.actionUserChangeBtnYn === 'Y'" href="#" class="report_view"
									style="margin-left: 10px" @click.prevent="ui.isOrgPersonPopupOpen = true">
									조치자 변경
								</a>
							</td>
						</tr>
						<tr v-if="item.refusalReason">
							<th>미승인 사유</th>
							<td colspan="5" class="report_table">
								{{ item.refusalReason }}
							</td>
						</tr>
					</tbody>
				</table>
				<!--댓글기능 추가-->
				<div class="comment_wrap">
					<div class="liked_com_wrap">
						<div :class="{ 'active': itemCnt.userFeelCnt == 1 }" class="heart" @click="addLike">
							<a href='javascript:void(0);'>
								<!--<i class="pi pi-heart-fill"></i>-->
								<i class="fa fa-heart-o fa-2x" aria-hidden="true"></i>
								<span>좋아요 </span>
								<span>{{ itemCnt.feelCnt }}</span>
							</a>
						</div>
						<div class="liked_com">
							<i class="pi pi-comments"></i>
							<span>댓글 </span>
							<span>{{ itemCnt.commentCnt }}</span>
						</div>
					</div>
					<div class="comment_txt_wrap" style="display: flex;">
						<div class="comment_txt_no_flex" style="width:90%;">
							<div class="txtArearBox" style="position:relative;width: 100%;">
								<input class="p-inputtext p-component" style="border:#fff;width:90%;" type="text"
									placeholder="댓글을 입력해주세요." v-model.trim="commentInfo.commentTxt"
									@keyup.enter="registerComment('r', this.proposalSeq)" />
								<div class="filebox" style="display: inline-block;padding-top: 8px;">
									<input type="file" id="image_filename_c" class="upload-hidden"
										v-on:change="changeFiles($event, 'c', 'i', 'r')"><label for="image_filename_c"><i
											class="pi pi-images" style="font-size:16px;color:#6A6A6A;"></i></label>
									<!--<input  type="file" id="ex_filename_c" class="upload-hidden" v-on:change="changeFiles($event, 'c', 'f')"><label for="ex_filename_c"><i class="pi pi-paperclip" style="font-size:16px;color:#6A6A6A;"></i></label>-->
								</div>
							</div>
							<!--<a href='javascript:void(0);'><i class="pi pi-images" style="font-size:16px;color:#6A6A6A;"></i></a>
							<a href='javascript:void(0);'><i class="pi pi-paperclip" style="font-size:16px;color:#6A6A6A;"></i></a>-->
							<ul class="clearFloat fileUpview main c" style="margin-left: 25px;text-align: left;">
								<li v-show="commentImgviewYn">
									<div class="imgThum">
										<img v-bind:src="commentImageData" style="width: 180px;height: 200px;">
									</div>
									<a href="javascript:;" class="btnPhotoRemove" v-on:click="removeFiles('c', 'i')">사진
										삭제</a>
								</li>
								<li v-show="commentFileYn">
									<div>{{ this.fileName }}&nbsp;<a href="javascript:;" style="color: gray;"
											v-on:click="removeFiles('c', 'f')">X</a></div>
								</li>
							</ul>
						</div>

						<a href='javascript:void(0);' class="submit_btn"
							@click="registerComment('r', this.proposalSeq)">등록</a>
					</div>
					<div v-for="(comment, index) in commentList" :key="index">
						<div class="comment_list">
							<div class="comment_pf" >
								<div><img class="com_pf" :src="IMAGE_URL + comment.createId+'.jpg'"></div>
								<div>
									<strong> {{ comment.displayName }}&nbsp;{{ comment.title }}</strong>&nbsp;
									<span>({{ comment.orgNm }})</span>&nbsp;
									<span style="color:#999;">{{ comment.createDt }}</span>&nbsp;
									<span v-if="this.userInfo.userId == comment.createId">
										<a href='javascript:void(0);' style="text-decoration: underline;font-size: 12px;"
											@click="updateReply(comment.commentSeq, 'comment', comment)">수정</a>
										/
										<a href='javascript:void(0);' style="text-decoration: underline;font-size: 12px;"
											@click="removeReply(comment.commentSeq, 'comment')">삭제</a>
									</span>
								</div>

							</div>

							<div class="comment_cont">
								{{ comment.commentContent }}
								<div v-for="(file, index) in comment.commentfiles" :key="index" class="imgThum">
									<div v-if="file.state == '' || file.state == 'I'">
										<img :src="`/she_files/sps/images/${file.serverFileNm}`"
											style="width: 180px;height: 200px;">
									</div>
									<div v-else>
										<!--<div style="cursor: pointer;text-decoration: underline;"  @click="fildDownload(file.fileSeq)">{{ file.originNm }}</div>-->
										<a :href="`/api/public/download.sp?fileSeq=${file.fileSeq}`"
											:download="file.originNm" :title="file.originNm"
											style="text-decoration: underline;">{{ file.originNm }}</a>
									</div>
								</div>
							</div>

							<!--댓글 수정 시작-->
							<div :class="[comment.commentSeq === updateSelected ? 'updateCommentY' : 'updateCommentN']">
								<div class="comment_txt_wrap"  style="margin-top: 15px;"> 
									<div class="comment_txt_no_flex" style="width:90%;">
										<div class="txtArearBox" style="position:relative;width: 100%;">
											<input class="p-inputtext p-component" style="border:#fff;width:90%;" type="text"
												placeholder="댓글을 입력해주세요." v-model.trim="commentInfo.updateCommentTxt"
												@keyup.enter="registerComment('u', comment.commentSeq)" />
											<div class="filebox" style="display: inline-block;padding-top: 8px;">
												<input type="file" id="image_filename_c_u" class="upload-hidden"
													v-on:change="changeFiles($event, 'c', 'i', 'u')"><label
													for="image_filename_c_u"><i class="pi pi-images"
														style="font-size:16px;color:#6A6A6A;"></i></label>
												<!--<input  type="file" id="ex_filename_c" class="upload-hidden" v-on:change="changeFiles($event, 'c', 'f')"><label for="ex_filename_c"><i class="pi pi-paperclip" style="font-size:16px;color:#6A6A6A;"></i></label>-->
											</div>
										</div>
										<ul class="clearFloat fileUpview main c" style="margin-left: 25px;text-align: left;">
											<li v-show="updateCommentImgviewYn">
												<div class="imgThum">
													<img v-bind:src=updateCommentImageData style="width: 180px;height: 200px;">
												</div>
												<a href="javascript:;" class="btnPhotoRemove"
													v-on:click="removeFiles('c', 'i', 'u')">사진
													삭제</a>
											</li>
										</ul>
									</div>
									<a href='javascript:void(0);' class="submit_btn"
										@click="registerComment('u', comment.commentSeq)">수정</a>
								</div>
							</div>
							<!--댓글 수정 끝-->

							<a href='javascript:void(0);' class="comment_btn"
								@click="addReply(comment.commentSeq)">답글({{ comment.replycnt }})</a>
						</div>
						<!--댓글-->
						<div v-if="comment.getreplylist.length > 0" class="comment_reply">
							<div v-for="(reply, index) in comment.getreplylist" :key="index" class="comment_list"
								style="font-size: 12px;">
								<div class="comment_pf">
									<div><img class="com_pf" :src="IMAGE_URL + reply.createId+'.jpg'">
									</div>
									<div>
										<strong>{{ reply.displayName }}&nbsp;{{ reply.title }}</strong>&nbsp;
										<span>({{ reply.orgNm }})</span>&nbsp;
										<span>{{ reply.createDt }}</span>&nbsp;
										<span v-if="this.userInfo.userId == reply.createId">
											<a href='javascript:void(0);'
												style="text-decoration: underline;font-size: 12px;"
												@click="updateReply(reply.replySeq, 'reply', reply)">수정</a>
											/
											<a href='javascript:void(0);'
												style="text-decoration: underline;font-size: 12px;"
												@click="removeReply(reply.replySeq, 'reply')">삭제</a>
										</span>
									</div>
								</div>
								<div class="comment_cont">
									{{ reply.replyContent }}
									<div v-for="(file, index) in reply.replyfiles" :key="index" class="imgThum">
										<div v-if="file.state == '' || file.state == 'I'">
											<img :src="`/she_files/sps/images/${file.serverFileNm}`"
												style="width: 180px;height: 200px;">
										</div>
										<div v-else>
											<!--<div style="cursor: pointer;text-decoration: underline;"  @click="fildDownload(file.fileSeq)">{{ file.originNm }}</div>-->
											<a :href="`/api/public/download.sp?fileSeq=${file.fileSeq}`"
												:download="file.originNm" :title="file.originNm"
												style="text-decoration: underline;">{{ file.originNm }}</a>
										</div>
									</div>
								</div>

								<!--답글 수정 시작-->
								<div style="margin-top: 15px;" :class="[reply.replySeq === updateSelected ? 'updateReplyY' : 'updateReplyN']">
									<div class="comment_txt_wrap">
										<div class="comment_txt" style="width:89%;background-color:#fff;">
											<div class="txtArearBox" style="position:relative;width: 100%;">
												<input class="p-inputtext p-component" style="border:#fff;width:90%;"
													type="text" placeholder="답글을 입력해주세요."
													v-model.trim="commentInfo.updateReplyTxt"
													@keyup.enter="registerReply('u', reply.replySeq)">
												<div class="filebox"
													style="display: inline-block;padding-top: 8px;width: 5%;">
													<input type="file" id="image_filename_r_u" class="upload-hidden"
														v-on:change="changeFiles($event, 'r', 'i', 'u')"><label
														for="image_filename_r_u"><i class="pi pi-images"
															style="font-size:16px;color:#6A6A6A;"></i></label>
													<!--<input  type="file" id="ex_filename_r" class="upload-hidden" v-on:change="changeFiles($event,'r', 'f')"><label for="ex_filename_r"><i class="pi pi-paperclip" style="font-size:16px;color:#6A6A6A;"></i></label>-->
												</div>
												<ul class="clearFloat fileUpview main r" style="text-align: left;">
													<li v-show="updateReplyImgviewYn">
														<div class="imgThum">
															<img v-bind:src="updateReplyImageData"
																style="width: 180px;height: 200px;">
														</div>
														<a href="javascript:;" class="btnPhotoRemove"
															v-on:click="removeFiles('r', 'i', 'u')">사진
															삭제</a>
													</li>
												</ul>
											</div>
										</div>
										<a href='javascript:void(0);' class="submit_btn"
											@click="registerReply('u', reply.replySeq)">수정</a>
									</div>
								</div>
								<!--답글 수정 끝-->
							</div>
						</div>
						<div :class="[comment.commentSeq === selected ? 'showY' : 'showN']">
							<div class="comment_txt_wrap">
								<div class="comment_txt" style="width:89%;background-color:#fff;">
									<div class="txtArearBox" style="position:relative;width: 100%;">
										<input class="p-inputtext p-component" style="border:#fff;width:90%;" type="text"
											placeholder="답글을 입력해주세요." v-model.trim="commentInfo.replyTxt"
											@keyup.enter="registerReply('r', comment.commentSeq)">
										<div class="filebox" style="display: inline-block;padding-top: 8px;width: 5%;">
											<input type="file" id="image_filename_r" class="upload-hidden"
												v-on:change="changeFiles($event, 'r', 'i', 'r')"><label
												for="image_filename_r"><i class="pi pi-images"
													style="font-size:16px;color:#6A6A6A;"></i></label>
											<!--<input  type="file" id="ex_filename_r" class="upload-hidden" v-on:change="changeFiles($event,'r', 'f')"><label for="ex_filename_r"><i class="pi pi-paperclip" style="font-size:16px;color:#6A6A6A;"></i></label>-->
										</div>
										<ul class="clearFloat fileUpview main r" style="text-align: left;">
											<li v-show="replyImgviewYn">
												<div class="imgThum">
													<img v-bind:src="replyImageData" style="width: 180px;height: 200px;">
												</div>
												<a href="javascript:;" class="btnPhotoRemove"
													v-on:click="removeFiles('r', 'i')">사진 삭제</a>
											</li>

										</ul>

									</div>

								</div>
								<a href='javascript:void(0);' class="submit_btn"
									@click="registerReply('r', comment.commentSeq)">등록</a>
							</div>
						</div>
					</div>
				</div>
			</div>
 
			<PButton v-if="item.updateBtnYn === 'Y' && item.stepCd == 10" label="수정" class="p-button-sm search_btn stat_btn"
				style="margin-right: 5px" @click="updateProposal(item.proposalSeq)" />
			<PButton v-if="item.withdrawBtnYn === 'Y'" label="신고철회" class="p-button-sm search_btn stat_btn"
				style="margin-right: 5px" @click="withdraw" />
				<!-- item.actionOrgAssignBtnYn === 'Y' -->

			<template v-if="!isLimtPrpsTypeCd(item.prpsTypeCd)">
				<PButton v-if="item.actionOrgAssignBtnYn === 'Y'" label="조치부서 배정@" class="p-button-sm search_btn stat_btn"
					style="margin-right: 5px" @click="openOrgPopup" />
				<PButton v-if="item.rejectBtnYn === 'Y'" label="미승인" class="p-button-sm registration_btn"
					style="margin-right: 5px; padding: 0.3rem 0.875rem" @click="ui.isRefusalReasonPopupOpen = true" />
				<PButton v-if="item.actionUserAssignBtnYn === 'Y'" label="조치자 지정" class="p-button-sm search_btn stat_btn"
					style="margin-right: 5px" @click="ui.isOrgPersonPopupOpen = true" />
			</template>

			<template v-else-if="isLimtPrpsTypeCd(item.prpsTypeCd) && isQualityAdminFlag">
				<PButton v-if="item.actionOrgAssignBtnYn === 'Y'" label="조치부서 배정#" class="p-button-sm search_btn stat_btn"
					style="margin-right: 5px" @click="openOrgPopup" />
				<PButton v-if="item.rejectBtnYn === 'Y'" label="미승인" class="p-button-sm registration_btn"
					style="margin-right: 5px; padding: 0.3rem 0.875rem" @click="ui.isRefusalReasonPopupOpen = true" />
				<PButton v-if="item.actionUserAssignBtnYn === 'Y'" label="조치자 지정" class="p-button-sm search_btn stat_btn"
					style="margin-right: 5px" @click="ui.isOrgPersonPopupOpen = true" />
			</template>

			<PButton v-if="item.deleteBtnYn === 'Y'" label="삭제" class="p-button-sm search_btn stat_btn"
				style="margin-top: 10px; margin-right: 5px" @click="deleteProposal" />
		</div>

		<!-- 미승인 사유 입력 팝업 -->
		<RefusalReasonPopup v-if="ui.isRefusalReasonPopupOpen" @refuse="refuse"
			@close="ui.isRefusalReasonPopupOpen = false" />
	</div>
	<!-- 상세 팝업 -->
<OrgPopup v-if="ui.isOrgPopupOpen" :up-org-id="orgPopup.upOrgId" :up-org-nm="orgPopup.upOrgNm" @select="updateActionOrg"
	@close="ui.isOrgPopupOpen = false" />
<!-- 조치자 선택 팝업 -->
<ActionUserPopup v-if="ui.isOrgPersonPopupOpen" :org-id="item.actionOrgId" :org-nm="item.actionOrgNm"
	:com-org-id="item.comOrgId" @select="updateActionUser" @close="ui.isOrgPersonPopupOpen = false" /></template>
