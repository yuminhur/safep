<script>
import PrpsstatTreePopup from '@/views/sps/prps/popup/prpsstatTreePopup.vue';

export default {
	components: { PrpsstatTreePopup },
	props: {
		item: {},
	},
	data() {
		return {
			ui: {
				isOrgPopupOpen: false,
			},
		};
	},
	emits: ['close'],
	mounted() {
		console.log(this.item);
	},
	methods: {
		close() {
			this.$emit('close');
		},
	},
};
</script>

<template>
	<div class="popup_wrap prpspops">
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
								<td>2022-11-10</td>
								<th>진행상태</th>
								<td>신고</td>
								<th>신고유형</th>
								<td>안전</td>
							</tr>
							<tr>
								<th>신고자</th>
								<td colspan="5" class="report_table">
									(주)도경이에스 공용<!--신고자 소속-->
									/ 이효환<!--신고자-->
								</td>
							</tr>
							<tr>
								<th>장소</th>
								<td colspan="5" class="report_table">
									부산공장<!--대분류-->
									/ S1CCL<!--중분류-->
									/ S1CCL 케빈 앞<!--세부장소-->
								</td>
							</tr>
							<tr class="report_cont">
								<th>신고사항</th>
								<td colspan="5" class="report_table">
									<div style="height: 160px; overflow: auto">
										케빈 앞 바닥이 시멘트부분이 깨져서 패인 부분에 발이 걸려서
										넘어질 위험이 있습니다.<!--신고내용-->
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
										:src="require('@/static/img/custom/test1.jpg')"
										alt="사진"
										preview
									/>
									<PImage
										:src="require('@/static/img/custom/test2.jpg')"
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
								<th>조치날자</th>
								<td colspan="3" style="text-align:left">2022-12-01</td>
							</tr>
							<tr>
								<th>조치부서</th>
								<td class="report_table">
									냉연도금생산팀<!--배정된 현업팀-->
									/ 1EGL<!--배정된 현업팀 1EGL-->
								</td>
								<th>조치자</th>
								<td class="report_table">
									김동국
									<a
										v-if="item.prpsPrcsStatCd <= 7"
										class="report_view"
										@click="ui.isOrgPopupOpen = true"
										style="margin-left: 0.15rem"
										>조치자 변경</a>
								</td>
							</tr>
							<tr style="height:170px">
								<th>조치사항</th>
								<td colspan="5" class="report_table">
									<div style="height: 199px; overflow: auto">
										케빈 앞 바닥이 시멘트부분이 깨져서 패인 부분에 발이 걸려서
										넘어질 위험이 있습니다.<!--조치내용-->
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
									<PImage
										:src="require('@/static/img/custom/test3.jpg')"
										alt="사진"
										preview
									/>
								</td>
							</tr>
						</tbody>
					</table>
				</div>
			</div>

			<PButton
				v-if="item.prpsPrcsStatCd === 7 || item.prpsPrcsStatCd === 8"
				label="승인"
				class="p-button-sm search_btn stat_btn"
			/>
			<PButton
				v-if="item.prpsPrcsStatCd === 6"
				label="수정"
				class="p-button-sm registration_btn"
				style="margin-right: 5px; padding: 0.3rem 0.875rem"
			/>
			<PButton
				v-if="item.prpsPrcsStatCd === 6"
				label="승인요청"
				class="p-button-sm search_btn stat_btn"
			/>
			<PButton
				label="반려"
				class="p-button-sm registration_btn"
				style="margin-right: 5px; margin-left: 5px; padding: 0.3rem 0.875rem"
				v-if="item.prpsPrcsStatCd === 8"
			/>
		</div>
	</div>

	<!-- 상세 팝업 -->
	<PrpsstatTreePopup
		v-if="ui.isOrgPopupOpen"
		@close="ui.isOrgPopupOpen = false"
	/>
</template>
