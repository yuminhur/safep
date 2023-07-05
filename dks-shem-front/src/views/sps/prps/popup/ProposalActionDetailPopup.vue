<!-- 조치사항 상세 팝업 -->

<script>
import { SessionUtil } from '@/utils/sessionUtil';

import RefusalReasonPopup from '@/views/sps/prps/popup/RefusalReasonPopup';

export default {
	components: {
		RefusalReasonPopup,
	},
	props: {
		proposalSeq: {
			type: Number,
			required: true,
		},
	},
	emits: ['edit', 'close'],
	data() {
		return {
			item: null,
			ui: {
				isOrgPersonPopupOpen: false,
				isRefusalReasonPopupOpen: false,
			},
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
		// 수정 버튼
		isShowEditBtn() {
			return (
				this.item.statusCd === '0500' &&
				(this.item.actionUserId === this.userInfo.userId ||
					this.isSafetyEnvHeadTeam)
			);
		},
		// 조치부서 승인 버튼
		isShowActionOrgApproveBtn() {
			return (
				this.item.statusCd === '0500' &&
				(this.item.actionOrgManagerId === this.userInfo.userId ||
					this.isSafetyEnvHeadTeam)
			);
		},
		// 안전환경팀 승인 버튼
		isShowSafetyTeamApproveBtn() {
			return (
				this.item.statusCd === '0600' &&
				(this.item.safetyTeamUserId === this.userInfo.userId ||
					this.isSafetyEnvHeadTeam)
			);
		},
	},
	mounted() {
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
						const item = response.data.rtnData.detail;
						this.item = item;

						if (this.item.actionContent == null) {
							this.item.actionContent = '내용없음'
						}
						//console.log(JSON.stringify(this.item));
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
		// 조치부서 팀장 승인
		async updateActionOrgApproved() {
			const b = confirm('승인하시겠습니까?');
			if (!b) return;

			const p = {
				proposalSeq: this.item.proposalSeq,
			};

			await this.doPost('/sps/api/proposal/updateActionOrgApproved.sp', p).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						this.alert('승인되었습니다.');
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
		// 안전환경팀 확인
		async updateToComplete() {
			const b = confirm(`확인하시겠습니까?`);
			if (!b) return;

			const p = {
				proposalSeq: this.item.proposalSeq,
			};

			await this.doPost('/sps/api/proposal/updateToComplete.sp', p).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						this.alert('확인되었습니다.');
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
		getContent(s) {
			return s.split('\n').join('<br>');
		},
		edit() {
			this.$emit('edit');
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
			<div class="action_wrap">
				<div>
					<div class="tit_c">신고내용</div>
					<div class="popup_cont">
					<table class="table_b" style="margin-bottom: 0px">
						<colgroup>
							<col width="14.3%" />
							<col width="19%" />
							<col width="14.3%" />
							<col width="19%" />
							<col width="14.3%" />
							<col width="19%" />
						</colgroup>
						<tbody>
							<tr>
								<th>등록일자</th>
								<td>{{ item.regDt }}</td>
								<th>진행상태</th>
								<td>{{ item.stepNm }}</td>
								<th>신고유형</th>
								<td>{{ item.prpsTypeNm }}</td>
							</tr>
							<tr>
								<th>신고자</th>
								<td colspan="5" class="report_table">
									{{ item.teamNm }} / {{ item.userNm }}
								</td>
							</tr>
							<tr>
								<th>장소</th>
								<td colspan="5" class="report_table">
									{{ item.place1Nm }} / {{ item.place2Nm }} /
									{{ item.placeDetail }}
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
									<div style="height: 160px; overflow: auto">
										{{ item.content }}
									</div>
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
					<!---->
				</div>
				</div>
				
				<div>
					<div class="tit_c">
						조치내용<span v-if="item.selfActionYn === 'Y'">(자가조치)</span>
					</div>
					<div class="popup_cont">
					<table class="table_b" style="margin-bottom: 0px">
						<colgroup>
							<col width="14.3%" />
							<col width="35.7%" />
							<col width="14.3%" />
							<col width="35.7%" />
						</colgroup>
						<tbody>
							<tr>
								<th>조치일자</th>
								<td colspan="3" style="text-align: left">
									{{ item.actionDt }}
								</td>
							</tr>
							<tr>
								<th>조치부서</th>
								<td class="report_table">
									{{ item.actionOrgNm }}
								</td>
								<th>조치자</th>
								<td class="report_table">
									{{ item.actionUserNm }}
								</td>
							</tr>
							<tr style="height: 257px">
								<th>조치사항</th>
								<td colspan="3" class="report_table">
									<div
										v-html="getContent(item.actionContent)"
										style="height: 235px; overflow: auto"
									/>
								</td>
							</tr>
							<tr>
								<th>조치사진</th>
								<td
									colspan="3"
									class="report_table table_imgs"
									style="padding: 10px; max-height: 180px; overflow-y: auto"
								>
									<template v-for="(image, i) in item.images">
										<PImage
											v-if="image.typeCd === '20'"
											:key="i"
											:src="`/she_files/sps/images/${image.serverFileNm}`"
											alt="사진"
											preview
										/>
									</template>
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
					<!---->
					</div>
				</div>
			</div>

			<!-- 조치부서 팀장 승인 버튼 -->
			<PButton
				v-if="isShowActionOrgApproveBtn"
				label="승인"
				class="p-button-sm search_btn stat_btn"
				style="margin-right: 5px"
				@click="updateActionOrgApproved"
			/>
			<!-- 안전환경팀 확인 버튼 -->
			<PButton
				v-if="isShowSafetyTeamApproveBtn"
				label="확인"
				class="p-button-sm search_btn stat_btn"
				style="margin-right: 5px"
				@click="updateToComplete"
			/>
			<!-- 조치자 수정 버튼 -->
			<PButton
				v-if="isShowEditBtn"
				label="수정"
				class="p-button-sm registration_btn"
				style="margin: 0px 5px; padding: 0.3rem 0.875rem"
				@click="edit"
			/>
			<!-- 자가조치건 확인(안전환경팀) 버튼 -->
			<PButton
				v-if="item.selfActionConfirmBtnYn === 'Y'"
				label="자가조치건 확인"
				class="p-button-sm search_btn stat_btn"
				style="margin-right: 5px"
				@click="updateToComplete"
			/>
			<!-- 자가조치건 미승인(안전환경팀) 버튼 -->
			<PButton
				v-if="item.rejectBtnYn === 'Y'"
				label="미승인"
				class="p-button-sm registration_btn"
				style="margin-right: 5px; padding: 0.3rem 0.875rem"
				@click="ui.isRefusalReasonPopupOpen = true"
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
</template>
