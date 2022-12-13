<!-- 조치사항 상세 팝업 -->

<script>
import { SessionUtil } from '@/utils/sessionUtil';
import OrgPersonPopup from '@/views/sps/prps/popup/OrgPersonPopup';

export default {
	components: { OrgPersonPopup },
	props: {
		proposalSeq: null,
	},
	emits: ['close'],
	data() {
		return {
			item: null,
			ui: {
				isOrgPersonPopupOpen: false,
			},
		};
	},
	computed: {
		userInfo() {
			return SessionUtil.getUserInfo();
		},
		// 내 조치건인지
		isMyProposal() {
			return this.item.actionUserId === this.userInfo.userId;
		},
		// 로그인 유저가 해당 사업자의 안전환경팀인지 여부
		isSafetyEnvTeam() {
			return (
				this.userInfo.isSafetyEnvTeam &&
				this.userInfo.safetyEnvTeamPlace1Cds.includes(this.item.place1Cd)
			);
		},
		// 조치부서 승인 버튼
		isShowActionOrgApproveBtn() {
			return (
				this.item.statusCd === '0500' &&
				this.item.actionOrgManagerId === this.userInfo.userId
			);
		},
		// 안전환경팀 승인 버튼
		isShowSafetyTeamApproveBtn() {
			return this.item.statusCd === '0600' && this.isSafetyEnvTeam;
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
						item.actionDt = new Date();
						this.item = item;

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
		// 조치자 변경
		async updateActionUser(user) {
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
		// 조치부서 팀장 승인
		async updateActionOrgApproved() {
			const b = confirm(`승인하시겠습니까?`);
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
		// 안전환경팀 승인
		async updateCompleted() {
			const b = confirm(`승인하시겠습니까?`);
			if (!b) return;

			const p = {
				proposalSeq: this.item.proposalSeq,
			};

			await this.doPost('/sps/api/proposal/updateCompleted.sp', p).then(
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
			<a class="popup_close" @click.prevent="close">
				<i class="pi pi-times" style="font-size: 24px"></i>
			</a>
			<div class="action_wrap">
				<div>
					<div class="tit_c">신고내용</div>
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
						</tbody>
					</table>
				</div>
				<div>
					<div class="tit_c">조치내용</div>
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
									<a
										href="#"
										class="report_view"
										@click="ui.isOrgPersonPopupOpen = true"
										style="margin-left: 0.15rem"
									>
										조치자 변경
									</a>
								</td>
							</tr>
							<tr style="height: 257px">
								<th>조치사항</th>
								<td colspan="5" class="report_table">
									<div style="height: 235px; overflow: auto">
										{{ item.actionContent }}
									</div>
								</td>
							</tr>
							<tr>
								<th>조치사진</th>
								<td
									colspan="5"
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
				</div>
			</div>

			<!-- 조치부서 팀장 승인 버튼 -->
			<PButton
				v-if="isShowActionOrgApproveBtn"
				label="승인"
				class="p-button-sm search_btn stat_btn"
				@click="updateActionOrgApproved"
			/>
			<!-- 안전환경팀 승인 버튼 -->
			<PButton
				v-if="isShowSafetyTeamApproveBtn"
				label="승인"
				class="p-button-sm search_btn stat_btn"
				@click="updateCompleted"
			/>
			<!-- 조치자 수정 버튼 -->
			<PButton
				v-if="isMyProposal && item.statusCd === '0500'"
				label="수정"
				class="p-button-sm registration_btn"
				style="margin-right: 5px; padding: 0.3rem 0.875rem"
			/>
		</div>
	</div>

	<!-- 조치자 변경 팝업 -->
	<OrgPersonPopup
		v-if="ui.isOrgPersonPopupOpen"
		@select="updateActionUser"
		@close="ui.isOrgPersonPopupOpen = false"
	/>
</template>
