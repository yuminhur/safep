<!-- 신고내용 상세 팝업 -->

<script>
import PrpsstatTreePopup from '@/views/sps/prps/popup/prpsstatTreePopup.vue';

export default {
	components: { PrpsstatTreePopup },
	props: {
		proposalSeq: null,
	},
	data() {
		return {
			item: null,
			ui: {
				isOrgPopupOpen: false,
			},
		};
	},
	emits: ['close'],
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
		// 팝업 닫기
		close() {
			this.$emit('close');
		},
	},
};
</script>

<template>
	<div class="popup_wrap prpspops" v-if="item != null">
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
							<a class="report_view" v-if="true">담당자 변경</a>
						</td>
					</tr>
				</tbody>
			</table>
			<PButton
				label="신고철회"
				class="p-button-sm search_btn stat_btn"
				v-if="item.prpsPrcsStatCd === 0"
				@click="withdraw"
			/>
			<PButton
				label="담당팀 배정"
				class="p-button-sm search_btn stat_btn"
				v-if="item.prpsPrcsStatCd === 1"
				@click="ui.isOrgPopupOpen = true"
			/>
			<PButton
				label="반려"
				class="p-button-sm registration_btn"
				style="margin-right: 5px; margin-left: 5px; padding: 0.3rem 0.875rem"
				v-if="item.prpsPrcsStatCd === 1"
			/>
			<PButton
				label="조치자 배정"
				class="p-button-sm search_btn stat_btn"
				v-if="item.prpsPrcsStatCd === 2"
				@click="ui.isOrgPopupOpen = true"
			/>
		</div>
	</div>

	<!-- 상세 팝업 -->
	<PrpsstatTreePopup
		v-if="ui.isOrgPopupOpen"
		@close="ui.isOrgPopupOpen = false"
	/>
</template>
