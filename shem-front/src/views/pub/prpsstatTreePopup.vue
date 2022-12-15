<template>
	<div class="unaprv_popup center">
		<a class="popup_close">
			<i class="pi pi-times" style="font-size: 24px"></i>
		</a>
		<div class="tit_c">미승인 사유 작성</div>
		<div class="unaprv_txt">
			<InputText type="text" v-model="value" placeholder="미승인 사유를 기입해주세요."/>
			<Button label="입력" class="p-button p-component p-button-sm search_btn stat_btn"></Button>
			<Button label="취소" class="p-button p-component p-button-sm registration_btn"></Button>
		</div>
	</div>
	<!--
	<div class="tree_popup">
		<div class="popup_box center">
			<a class="popup_close">
				<i class="pi pi-times" style="font-size: 24px"></i>
			</a>
			<div class="tit_c">
				담당팀 배정
			</div>
			<div class="group_tree">
				<OrgPersonTree selection-mode="single" @onNodeSelect="onNodeSelect">
				</OrgPersonTree>
			</div>
			<Button label="확인" class="p-button-sm search_btn stat_btn"></Button>
		</div>
	</div>
	-->
</template>

<script>
import Button from 'primevue/button';
import OrgPersonTree from '@/components/orgPersonTree.vue';
import InputText from 'primevue/inputtext';

export default {
	components: {
		Button,
		OrgPersonTree,
		InputText
	},
};
</script>
