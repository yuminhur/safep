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
		<div class="tit_c">미승인 사유</div>
		<div class="unaprv_txt">
			<!--드롭 박스가 안들어가요..살려주세여,,....-->
			<!--select box 옵션값이 기타(직접 사유 작성) 일때만 활성화 or 나타나도록-->
			<PInputText
				type="text"
				v-model="refusalReason"
				placeholder="사유 직접 기입"
				maxlength="1000"
				disabled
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
