<!-- 조치사항 입력 팝업 -->

<script>
import { SessionUtil } from '@/utils/sessionUtil.js';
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
				isOrgPopupOpen: false,
				isOrgPersonPopupOpen: false,
			},
			images: [],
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
		// 신고 철회 버튼(조치자 지정 전까지 가능)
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
		// 신고 상세 조회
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
		// 조치자 선택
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
								<th>제목</th>
								<td colspan="5" class="report_table">
									{{ item.title }}
								</td>
							</tr>
							<tr>
								<th>장소</th>
								<td colspan="5" class="report_table">
									{{ item.place1Nm }} / {{ item.place2Nm }} /
									{{ item.placeDetail }}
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
									<PImage
										v-for="(image, i) in item.images"
										:key="i"
										:src="`/she_files/sps/images/${image.serverFileNm}`"
										alt="사진"
										preview
									/>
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
									{{ userInfo.userNm }}
									<a
										href="#"
										class="report_view"
										@click="ui.isOrgPersonPopupOpen = true"
									>
										조치자 변경
									</a>
								</td>
							</tr>
							<tr>
								<th>조치사항</th>
								<td colspan="3" class="report_table">
									<div style="height: 162px">
										<PTextarea
											placeholder="조치내용 작성 시, 신고내용을 바탕으로 어떠한 조치가 이루어 졌는지 구체적으로 작성하여 주세요."
										/>
										<div style="color: #888">
											ex) A4동 소화관 배관앞에 충돌방지용 표지판을 세워두고,
											반사테이프부착<br />&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;차후에는
											파이프 보호용 가드레일을 설치해줄 것을 건의했습니다.
										</div>
									</div>
								</td>
							</tr>
							<tr class="report_table">
								<th>조치사진</th>
								<td colspan="3" class="report_table">
									<!--                <FileUpload-->
									<!--                    :multiple="true"-->
									<!--                    v-model:disabled="disableYn"-->
									<!--                    v-model:tmpFiles="prpsCntnFileList"-->
									<!--                    @select="getFiles"-->
									<!--                    @remove="getRemoveFiles"-->
									<!--                    :maxFileSize="100000000"-->
									<!--                    :fileLimit="2"-->
									<!--                    accept="image/*"></FileUpload>-->
									<PFileUpload
										name="demo[]"
										url="https://www.primefaces.org/upload.php"
										:multiple="true"
										accept="image/*"
										:max-file-size="1000000"
										:choose-label="'파일선택'"
										:show-upload-button="false"
										:show-cancel-button="false"
										@upload="onAdvancedUpload($event)"
										@select="onSelectedFiles"
									>
										<template #content="{ files, uploadedFiles }">
											<span v-for="file in files" :key="file">
												<PImage
													:src="file.objectURL"
													:alt="file.name"
													preview
												/>
												<PButton
													class="p-button-text p-button-secondary p-button-rounded"
													icon="pi pi-times"
													style="display: block"
												/>
											</span>
										</template>
										<!--
                  <template #empty>
                    <p>
                      조치사진을 첨부해주세요.
                    </p>
                  </template>
                  -->
									</PFileUpload>
								</td>
							</tr>
						</tbody>
					</table>
				</div>
			</div>
			<PButton
				label="등록"
				class="p-button-sm search_btn stat_btn"
				@click.prevent="close"
			/>
		</div>
	</div>

	<!-- 상세 팝업 -->
	<OrgPersonPopup
		v-if="ui.isOrgPersonPopupOpen"
		@select="updateActionUser"
		@close="ui.isOrgPersonPopupOpen = false"
	/>
</template>
