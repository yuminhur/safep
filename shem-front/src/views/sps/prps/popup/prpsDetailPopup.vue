<!-- 신고내용 상세 팝업 -->

<script>
import PrpsstatTreePopup from '@/views/sps/prps/popup/prpsstatTreePopup.vue';

export default {
	components: { PrpsstatTreePopup },
	props: {
		item: null,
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
	<div class="popup_wrap prpspops">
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
						<th>제목</th>
						<td colspan="5" class="report_table">
							라인 안전 조치가 필요하여 신고합니다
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
						</td>
					</tr>
					<tr>
						<th>조치부서</th>
						<td colspan="5" class="report_table">
							<template v-if="item.prpsPrcsStatCd >= 2">
								냉연도금생산팀<!--배정된 현업팀-->
								/ 1EGL<!--배정된 현업팀 1EGL-->
							</template>
						</td>
					</tr>
					<tr>
						<th>조치자</th>
						<td colspan="5" class="report_table">
							<template v-if="item.prpsPrcsStatCd >= 3">
								김동국
								<!-- <a class="report_view">담당자 변경</a>-->
							</template>
						</td>
					</tr>
				</tbody>
			</table>
			<PButton
				label="신고철회"
				class="p-button-sm search_btn stat_btn"
				style="margin: 0px 5px;"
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
				label="미승인"
				class="p-button-sm registration_btn"
				style="margin-right: 5px; margin-left: 5px; padding: 0.3rem 0.875rem"
				v-if="item.prpsPrcsStatCd === 1"
			/>
			<PButton
				label="조치자 지정"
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
