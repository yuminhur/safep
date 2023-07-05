<!-- 신고내용 상세 팝업 -->

<script>
import { SessionUtil } from '@/utils/sessionUtil.js';

import OrgPopup from '@/views/sps/prps/popup/OrgPopup';
import ActionUserPopup from '@/views/sps/prps/popup/ActionUserPopup';
import RefusalReasonPopup from '@/views/sps/prps/popup/RefusalReasonPopup';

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
	},
	emits: ['close'],
	data() {
		return {
			item: null,
			ui: {
				isOrgPopupOpen: false,
				isOrgPersonPopupOpen: false,
				isRefusalReasonPopupOpen: false,
			},
			orgPopup: { upOrgId: '', upOrgNm: '' },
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
		console.log(this.userInfo);
		this.getDetail();
	},
	methods: {
		// 신고 상세 조회
		async getDetail() {
			const p = {
				proposalSeq: this.proposalSeq,
			};
			await this.doPost('/sps/api/proposal/getDetail.sp', p).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						this.item = response.data.rtnData.detail;
						//console.log(JSON.stringify( this.item));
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
 
			if (place1Cd === '0001' || this.isSafetyEnvHeadTeam) {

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
			this.$emit('close');
		},
	},
};
</script>

<template>
	<div v-if="item != null" class="popup_wrap prpspops">
		<div class="popup_box center">
			<a href="#" class="popup_close" @click.prevent="close">
				<i class="pi pi-times" style="font-size: 24px"></i>
			</a>
			<div class="tit_c">신고내용  </div>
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
							<td>{{ item.prpsTypeNm }}  </td>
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
								<div
									style="height: 160px; overflow: auto"
									v-html="getContent(item.content)"
								/>
							</td>
						</tr>
						<tr>
							<th>신고사진</th>
							<td
								colspan="5"
								class="report_table table_imgs"
								style="padding: 10px; max-height: 180px; overflow-y: auto"
							>
								<template v-for="(image, i) in item.images">
									<PImage
										v-if="image.typeCd === '10'"
										:key="i"
										:src="`/she_files/sps/images/${image.serverFileNm}`"
										alt="사진"
										preview
									/>
								</template>
							</td>
						</tr>
						<tr v-if="item.actionOrgId">
							<th>조치부서</th>
							<td colspan="5" class="report_table">
								{{ item.actionOrgNm }}
								<a
									v-if="item.actionOrgChangeBtnYn === 'Y'"
									href="#"
									class="report_view"
									style="margin-left: 10px"
									@click.prevent="openOrgPopup"
								>
									조치부서 변경
								</a>
							</td>
						</tr>
						<tr v-if="item.actionUserId">
							<th>조치자</th>
							<td colspan="5" class="report_table">
								{{ item.actionUserNm }}
								<a
									v-if="item.actionUserChangeBtnYn === 'Y'"
									href="#"
									class="report_view"
									style="margin-left: 10px"
									@click.prevent="ui.isOrgPersonPopupOpen = true"
								>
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
						<a href="" class="liked_com">
							<i class="pi pi-heart-fill"></i>
							<span>좋아요 </span>
							<span>1</span>
						</a>
						<div class="liked_com">
							<i class="pi pi-comments"></i>
							<span >댓글 </span>
							<span>1</span>
						</div>
					</div>
					<div class="comment_txt_wrap">
						<div class="comment_txt" style="width:89%;">
							<input class="p-inputtext p-component" style="border:#fff;width:90%;" type="text" placeholder="댓글을 입력해주세요.">
							<a href=""><i class="pi pi-images" style="font-size:16px;color:#6A6A6A;"></i></a>
							<a href=""><i class="pi pi-paperclip" style="font-size:16px;color:#6A6A6A;"></i></a>
						</div>
						<a href="" class="submit_btn">등록</a>
					</div>
					<div class="comment_list">
						<div class="comment_pf">
							<div><img class="com_pf" src="https://band.dongkuk.com/service/getProfileImage.action?socialPerId=she.cmn"></div>
							<div>
								<strong>천기윤 부장</strong>&nbsp;
								<span>(에스엘이엠씨)</span>&nbsp;
								<span style="color:#999;">2023-02-0210:54:33(GMT+9)</span>
							</div>
						</div>
						<div class="comment_cont">
							댓글본문
						</div>
						<a href="" class="comment_btn">답글(0)</a>
					</div>
					<!--댓글-->
					<div class="comment_reply">
						<!--답글 입력창-->
						<div class="comment_txt_wrap">
							<div class="comment_txt" style="width:89%;background-color:#fff;">
								<input class="p-inputtext p-component" style="border:#fff;width:90%;" type="text" placeholder="답글을 입력해주세요.">
								<a href=""><i class="pi pi-images" style="font-size:16px;color:#6A6A6A;"></i></a>
								<a href=""><i class="pi pi-paperclip" style="font-size:16px;color:#6A6A6A;"></i></a>
							</div>
							<a href="" class="submit_btn">등록</a>
						</div>
						<!--답글-->
						<div class="comment_list">
							<div class="comment_pf">
								<div><img class="com_pf" src="https://band.dongkuk.com/service/getProfileImage.action?socialPerId=she.cmn"></div>
								<div>
									<strong>천기윤 부장</strong>&nbsp;
									<span>(에스엘이엠씨)</span>&nbsp;
									<span>2023-02-0210:54:33(GMT+9)</span>
								</div>
							</div>
							<div class="comment_cont">
								답글본문
							</div>
						</div>
					</div>
				</div>
			</div>

			<PButton
				v-if="item.withdrawBtnYn === 'Y'"
				label="신고철회"
				class="p-button-sm search_btn stat_btn"
				style="margin-right: 5px"
				@click="withdraw"
			/>
			<PButton
				v-if="item.actionOrgAssignBtnYn === 'Y'"
				label="조치부서 배정"
				class="p-button-sm search_btn stat_btn"
				style="margin-right: 5px"
				@click="openOrgPopup"
			/>
			<PButton
				v-if="item.rejectBtnYn === 'Y'"
				label="미승인"
				class="p-button-sm registration_btn"
				style="margin-right: 5px; padding: 0.3rem 0.875rem"
				@click="ui.isRefusalReasonPopupOpen = true"
			/>
			<PButton
				v-if="item.actionUserAssignBtnYn === 'Y'"
				label="조치자 지정"
				class="p-button-sm search_btn stat_btn"
				style="margin-right: 5px"
				@click="ui.isOrgPersonPopupOpen = true"
			/>
			<PButton
				v-if="item.deleteBtnYn === 'Y'"
				label="삭제"
				class="p-button-sm search_btn stat_btn"
				style="margin-top: 10px; margin-right: 5px"
				@click="deleteProposal"
			/>
		</div>

		<!-- 미승인 사유 입력 팝업 -->
		<RefusalReasonPopup
			v-if="ui.isRefusalReasonPopupOpen"
			@refuse="refuse"
			@close="ui.isRefusalReasonPopupOpen = false"
		/>
	</div>  
	<!-- 상세 팝업 -->
	<OrgPopup
		v-if="ui.isOrgPopupOpen"
		:up-org-id="orgPopup.upOrgId"
		:up-org-nm="orgPopup.upOrgNm"
		@select="updateActionOrg"
		@close="ui.isOrgPopupOpen = false"
	/>
	<!-- 조치자 선택 팝업 -->
	<ActionUserPopup
		v-if="ui.isOrgPersonPopupOpen"
		:org-id="item.actionOrgId"
		:org-nm="item.actionOrgNm"
		:com-org-id="item.comOrgId"
		@select="updateActionUser"
		@close="ui.isOrgPersonPopupOpen = false"
	/>
</template>
