<!-- 신고내용 상세 팝업 -->

<script>
import { SessionUtil } from '@/utils/sessionUtil.js';

import OrgPopup from '@/views/sps/prps/popup/OrgPopup';
import OrgPersonPopup from '@/views/sps/prps/popup/OrgPersonPopup';

export default {
	components: { OrgPopup, OrgPersonPopup },
	props: {
		proposalSeq: null,
	},
	emits: ['close'],
	data() {
		return {
			item: null,
			ui: {
				isOrgPopupOpen: false,
				isOrgPersonPopupOpen: false,
			},
		};
	},
	computed: {
		userInfo() {
			return SessionUtil.getUserInfo();
		},
		// 내 신고건인지
		isMyProposal() {
			return this.item.userId === this.userInfo.userId;
		},
		// 조치자 변경 버튼
		isActionUserChangable() {
			return this.item.statusCd >= '0400' && this.item.statusCd < '0500';
		},
		// 신고 철회 버튼(담당자 지정 전까지 가능)
		isShowWithdrawBtn() {
			return this.isMyProposal && this.item.statusCd < '0400';
		},
		// 반려 버튼
		isShowRejectBtn() {
			return this.item.statusCd < '0300';
		},
		// 조치부서 배정 버튼
		isShowTeamAssignBtn() {
			return this.item.statusCd < '0300';
		},
		// 조치자 배정 버튼
		isShowUserAssignBtn() {
			return this.item.statusCd >= '0300' && this.item.statusCd < '0400';
		},
	},
	mounted() {
		this.getDetail();
	},
	methods: {
		async getDetail() {
			const p = {
				proposalSeq: this.proposalSeq,
			};
			await this.doPost('/sps/api/proposal/getDetail.sp', p).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						this.item = response.data.rtnData.detail;
						console.log(this.item);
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
			if (b) this.close();
		},
		// 조치부서 선택
		async updateActionOrg(list) {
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
		// 조치부서 선택
		async updateActionUser(user) {
			console.log(user);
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
			<a href="#none" class="popup_close" @click.prevent="close">
				<i class="pi pi-times" style="font-size: 24px"></i>
			</a>
			<div class="tit_c">신고내용</div>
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
						<td>{{ item.prpsTypeNm }}</td>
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
							<PImage
								v-if="item.images.length >= 1"
								:src="`/she_files/sps/images/${item.images[0].serverFileNm}`"
								alt="사진"
								preview
							/>
							<PImage
								v-if="item.images.length === 2"
								:src="`/she_files/sps/images/${item.images[1].serverFileNm}`"
								alt="사진"
								preview
							/>
						</td>
					</tr>
					<tr>
						<th>조치부서</th>
						<td colspan="5" class="report_table">
							{{ item.actionOrgNm }}
						</td>
					</tr>
					<tr>
						<th>조치자</th>
						<td colspan="5" class="report_table">
							{{ item.actionUserNm }}
							<a v-if="isActionUserChangable" href="#" class="report_view">
								담당자 변경
							</a>
						</td>
					</tr>
				</tbody>
			</table>
			<PButton
				v-if="isShowWithdrawBtn"
				label="신고철회"
				class="p-button-sm search_btn stat_btn"
				@click="withdraw"
			/>
			<PButton
				v-if="isShowTeamAssignBtn"
				label="조치부서 배정"
				class="p-button-sm search_btn stat_btn"
				@click="ui.isOrgPopupOpen = true"
			/>
			<PButton
				v-if="isShowRejectBtn"
				label="반려"
				class="p-button-sm registration_btn"
				style="margin-right: 5px; margin-left: 5px; padding: 0.3rem 0.875rem"
			/>
			<PButton
				v-if="isShowUserAssignBtn"
				label="조치자 배정"
				class="p-button-sm search_btn stat_btn"
				@click="ui.isOrgPersonPopupOpen = true"
			/>
		</div>
	</div>

	<!-- 상세 팝업 -->
	<OrgPopup
		v-if="ui.isOrgPopupOpen"
		@select="updateActionOrg"
		@close="ui.isOrgPopupOpen = false"
	/>
	<!-- 상세 팝업 -->
	<OrgPersonPopup
		v-if="ui.isOrgPersonPopupOpen"
		@select="updateActionUser"
		@close="ui.isOrgPersonPopupOpen = false"
	/>
</template>
