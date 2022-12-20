<!-- 조치부서 선택 팝업 -->

<script>
import OrgTree from '@/components/OrgTree.vue';

export default {
	components: {
		OrgTree,
	},
	emits: ['select', 'close'],
	props: {
		upOrgId: {
			type: String,
			required: true,
		},
		upOrgNm: {
			type: String,
			required: true,
		},
	},
	data() {
		return {
			selectedOrgs: [],
		};
	},
	methods: {
		select() {
			this.$emit('select', this.selectedOrgs);
			this.close();
		},
		close() {
			this.$emit('close');
		},
	},
};
</script>

<template>
	<div class="tree_popup">
		<div class="popup_box center">
			<a href="#" class="popup_close" @click.prevent="close">
				<i class="pi pi-times" style="font-size: 24px"></i>
			</a>
			<div class="tit_c">조치부서 배정</div>
			<div class="group_tree" style="width: 400px">
				<OrgTree
					v-model="selectedOrgs"
					:up-org-id="upOrgId"
					:up-org-nm="upOrgNm"
				/>
			</div>
			<PButton
				label="확인"
				class="p-button-sm search_btn stat_btn"
				@click.prevent="select"
			/>
		</div>
	</div>
</template>
