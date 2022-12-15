<!-- 미승인 사유 입력 팝업 -->

<script>
export default {
	components: {},
	emits: ['refuse', 'close'],
	data() {
		return {
			refusalReason: '',
		};
	},
	methods: {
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
		<div class="tit_c">미승인 사유 작성</div>
		<div class="unaprv_txt">
			<PInputText
				type="text"
				v-model="refusalReason"
				placeholder="미승인 사유를 기입해주세요."
				maxlength="1000"
			/>
			<PButton
				label="입력"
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
