<!-- 미승인 사유 입력 팝업 -->

<script>
export default {
	components: {},
	emits: ['refuse', 'close'],
	data() {
		return {
			ui: {
				refusalReasonCd: null,
			},
			refusalReason: '',
			commonCode: {
				refusalReasonCdList: [],
			},
		};
	},
	watch: {
		'ui.refusalReasonCd'(v) {
			if (v === '40') {
				this.refusalReason = '';
			} else {
				this.refusalReason = this.commonCode.refusalReasonCdList?.find(
					(o) => o.cdVal === v,
				).cdNm;
			}
		},
	},
	mounted() {
		this.init();
	},
	methods: {
		async init() {
			await this.initCodeList();
		},
		async initCodeList() {
			await Promise.all([
				this.getCmonCdList(
					'REFUSAL_REASON_CD',
					this.commonCode.refusalReasonCdList,
				),
			]);
		},
		refuse() {
			this.$emit('refuse', this.refusalReason);
		},
		close() {
			this.$emit('close');
		},
	},
};
</script>

<template>
	<div class="unaprv_popup center">
		<a href="#" class="popup_close" @click.prevent="close">
			<i class="pi pi-times" style="font-size: 24px"></i>
		</a>
		<div class="tit_c">미승인 사유</div>
		<div class="unaprv_txt">
			<PDropdown
				v-model="ui.refusalReasonCd"
				:options="commonCode.refusalReasonCdList"
				option-label="cdNm"
				option-value="cdVal"
				placeholder="미승인 사유 선택"
				style="margin-bottom: 10px"
			/>
			<PInputText
				v-if="ui.refusalReasonCd === '40'"
				type="text"
				v-model="refusalReason"
				placeholder="사유 직접 기입"
				maxlength="1000"
			/>
			<PButton
				label="확인"
				class="p-button p-component p-button-sm search_btn stat_btn"
				@click="refuse"
			/>
			<PButton
				label="취소"
				class="p-button p-component p-button-sm registration_btn"
				@click="close"
			/>
		</div>
	</div>
</template>
