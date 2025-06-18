<!-- 조치사항 입력 팝업 -->

<script>
import { SessionUtil } from '@/utils/sessionUtil.js';
import imageCompression from 'browser-image-compression';

import ActionUserPopup from '@/views/sps/prps/popup/ActionUserPopup';
import RefusalReasonPopup from '@/views/sps/prps/popup/RefusalReasonPopup';

export default {
	components: {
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
		isUpdate: {
			type: Boolean,
			default: false,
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
			images: [],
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
		// 내 신고건인지
		isMyProposal() {
			return this.item.userId === this.userInfo.userId;
		},
		// 로그인 유저가 해당 사업자의 안전환경팀인지 여부
		isSafetyEnvTeam() {
			return (
				this.userInfo.isSafetyEnvTeam &&
				this.userInfo.safetyEnvTeamPlace1Cds.includes(this.item.place1Cd)
			);
		},
		// 조치자 변경 버튼
		isActionUserChangable() {
			return (
				this.item.statusCd >= '0400' &&
				this.item.statusCd < '0500' &&
				(this.item.actionOrgId === this.userInfo.orgId ||
					this.isSafetyEnvTeam ||
					this.isSafetyEnvHeadTeam)
			);
		},
		// 미승인 버튼
		isShowRejectBtn() {
			return this.item.rejectBtnYn === 'Y';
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
						if (!item.actionDt) {
							item.actionDt = new Date();
						}
						if (!item.actionContent) {
							item.actionContent = '';
						}
						this.item = item;

						// console.log(this.item);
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
		// 등록
		async save() {
			if (!this.validateForm()) return;

			const b = confirm('등록하시겠습니까?');
			if (!b) return;

			const formData = new FormData();

			for (const key in this.item) {
				// eslint-disable-next-line no-prototype-builtins
				if (this.item.hasOwnProperty(key)) {
					formData.append(key, this.item[key]);
				}
			}
			formData.set('actionDt', this.getDateFormat(this.item.actionDt));

			// 이미지 사이즈/용량 줄임
			const options = {
				maxSizeMB: 1,
				maxWidthOrHeight: 1600,
				useWebWorker: true,
			};

			for (const file of this.images) {
				try {
					formData.append('images', await imageCompression(file, options));
				} catch (error) {
					console.log(error);
				}
			}

			await this.doPostForm(
				'/sps/api/proposal/updateActionDetail.sp',
				formData,
			).then((response) => {
				if (response.data.rtnCd === '00') {
					this.alert('등록되었습니다.');
					this.close();
				} else {
					this.alert(response.data.rtnMsg);
				}
			});
		},
		validateForm() {
			const p = this.item;
			let b = true;

			if (!p.actionDt) {
				this.alert('조치일을 입력해 주세요.');
				b = false;
			} else if (!p.actionContent.trim()) {
				this.alert('조치사항을 입력해 주세요.');
				b = false;
			} else if (!this.images.length) {
				this.alert('조치사진을 등록해 주세요.');
				b = false;
			} else if (this.images.length > 2) {
				this.alert('조치사진은 1~2장만 등록해 주세요.');
				b = false;
			}

			return b;
		},
		onSelectedFiles(event) {
			const files = event.files;
			if (files.length > 2) {
				this.alert('조치사진은 1~2장만 업로드가 가능합니다.');
			}
			this.images = files;
		},
		onRemoveTemplatingFile(files, removeFileCallback, i) {
			this.images = files;
			removeFileCallback(i);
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
		// 조치부서 재배정
		reassign() {
			const b = confirm('조치부서를 재배정하시겠습니까?');
			if (!b) return;

			const p = {
				proposalSeq: this.item.proposalSeq,
			};
			this.doPost('/sps/api/proposal/updateReassignActionOrg.sp', p).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						this.alert('조치부서가 초기화되었습니다.');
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
			this.$emit('close',this.currentPage);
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
									<div style="height: 208px; overflow: auto">
										{{ item.content }}
									</div>
								</td>
							</tr>
							<tr>
								<th>신고사진</th>
								<td colspan="5" class="report_table table_imgs">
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
									<PCalendar
										v-model="item.actionDt"
										class="period"
										date-format="yy-mm-dd"
										selection-mode="single"
									/>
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
										v-if="isActionUserChangable"
										href="#"
										class="report_view"
										@click.prevent="ui.isOrgPersonPopupOpen = true"
										style="margin-left: 0.15rem"
									>
										조치자 변경
									</a>
								</td>
							</tr>
							<tr>
								<th>조치사항</th>
								<td colspan="3" class="report_table">
									<div style="height: 182px">
										<PTextarea
											v-model="item.actionContent"
											placeholder="조치내용 작성 시, 신고내용을 바탕으로 어떠한 조치가 이루어 졌는지 구체적으로 작성하여 주세요."
										/>
										<div style="color: #888">
											ex) A4동 소화관 배관 앞에 충돌방지용 표지판을 세워두고,
											반사테이프부착<br />&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;차후에는
											파이프 보호용 가드레일을 설치해줄 것을 건의했습니다.
										</div>
									</div>
								</td>
							</tr>
							<tr class="report_table">
								<th>
									조치사진
									<br />
									&nbsp;(1~2장)
								</th>
								<td colspan="3" class="report_table">
									<PFileUpload
										name="images[]"
										accept="image/jpeg, image/png"
										:multiple="true"
										:max-file-size="10000000"
										:file-limit="2"
										choose-label="파일선택"
										:show-upload-button="false"
										:show-cancel-button="false"
										:invalid-file-size-message="'{0}: 파일 크기가 너무 큽니다. {1} 이하 파일을 업로드해 주세요.'"
										:invalid-file-limit-message="'파일은 {0}개까지만 업로드 가능합니다.'"
										@select="onSelectedFiles"
									>
										<template #content="{ files, removeFileCallback }">
											<span v-for="(file, i) in files" :key="i">
												<PImage
													:src="file.objectURL"
													:alt="file.name"
													preview
												/>
												<PButton
													class="p-button-text p-button-secondary p-button-rounded"
													icon="pi pi-times"
													style="display: block"
													@click="
														onRemoveTemplatingFile(files, removeFileCallback, i)
													"
												/>
											</span>
										</template>
									</PFileUpload>
								</td>
							</tr>
						</tbody>
					</table>
				</div>
			</div>

			<PButton
				v-if="isShowRejectBtn"
				label="미승인"
				class="p-button-sm registration_btn"
				style="margin-right: 5px; padding: 0.3rem 0.875rem"
				@click="ui.isRefusalReasonPopupOpen = true"
			/>
			<PButton
				label="승인요청"
				class="p-button-sm search_btn stat_btn"
				style="margin-right: 5px"
				@click.prevent="save"
			/>
			<PButton
				v-if="item.actionOrgReassignBtnYn === 'Y'"
				label="조치부서 재배정"
				class="p-button-sm registration_btn"
				style="padding: 0.3rem 0.875rem"
				@click="reassign"
			/>
		</div>

		<!-- 미승인 사유 입력 팝업 -->
		<RefusalReasonPopup
			v-if="ui.isRefusalReasonPopupOpen"
			@refuse="refuse"
			@close="ui.isRefusalReasonPopupOpen = false"
		/>
	</div>
 
	<!-- 조치자 변경 팝업 -->
	<ActionUserPopup
		v-if="ui.isOrgPersonPopupOpen"
		:org-id="item.actionOrgId"
		:org-nm="item.actionOrgNm"
		:com-org-id="item.comOrgId"
		@select="updateActionUser"
		@close="ui.isOrgPersonPopupOpen = false"
	/>
</template>
