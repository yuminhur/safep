<script>
import OrgTree from '@/components/OrgTree.vue';

export default {
	components: {
		OrgTree,
	},
	props: {
		modelValue: Array,
	},
	emits: ['select', 'close'],
	data() {
		return {
			selectedOrgs: [],
		};
	},
	methods: {
		select() {
			// this.$emit('update:modelValue', this.selectedOrgs);
			this.$emit('select', this.selectedOrgs);
			// this.orgPopupRow.orgId = this.selectedOrgs[0].orgId;
			// this.orgPopupRow.orgNm = this.selectedOrgs[0].orgNm;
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
			<div class="tit_c">
				담당팀 배정<!--단계에 따라 담당팀 배정/조치자 지정-->
			</div>
			<div class="group_tree">
				<OrgTree v-model="selectedOrgs" />
			</div>
			<PButton
				label="확인"
				class="p-button-sm search_btn stat_btn"
				@click.prevent="select"
			/>
		</div>
	</div>
</template>
