<script>
import OrgPersonTree from '@/components/orgPersonTree.vue';

export default {
	components: {
		OrgPersonTree,
	},
	emits: ['close'],
	mounted() {},
	data() {
		return {
			selectedNode: null,
		};
	},
	methods: {
		onNodeSelect(node) {
			console.log(node);
			this.selectedNode = node;
			return;
			this.params.orgId = '';
			this.params.userId = '';
			if (node.div === 'ORG') {
				this.params.orgId = node.key;
			} else if (node.div === 'EMP') {
				this.params.orgId = node.orgId;
				this.params.userId = node.key;
			}
		},
		select() {
			// this.$emit('update:modelValue', this.selectedOrgs);
			if (this.selectedNode.div === 'ORG') {
				this.alert('조치자를 선택해 주세요.');
				return;
			}
			this.$emit('select', this.selectedNode);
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
			<a class="popup_close" @click.prevent="close">
				<i class="pi pi-times" style="font-size: 24px"></i>
			</a>
			<div class="tit_c">
				조치자 배정<!--단계에 따라 담당팀 배정/조치자 지정-->
			</div>
			<div class="group_tree">
				<OrgPersonTree selection-mode="single" @onNodeSelect="onNodeSelect" />
			</div>
			<PButton
				label="확인"
				class="p-button-sm search_btn stat_btn"
				@click.prevent="$emit('close')"
			/>
		</div>
	</div>
</template>
