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
			console.log(this.selectedNode);
			if (this.selectedNode.div === 'ORG') {
				this.alert('조치자를 선택해 주세요.');
				return;
			}
			this.$emit('select', {
				userId: this.selectedNode.key,
				userNm: this.selectedNode.userNm,
			});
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
				label="배정"
				class="p-button-sm search_btn stat_btn"
				@click.prevent="select"
			/>
		</div>
	</div>
</template>
