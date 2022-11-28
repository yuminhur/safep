<script>
import OrgPersonTree from '@/components/orgPersonTree.vue';

export default {
	components: {
		OrgPersonTree,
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
	<div class="tree_popup">
		<div class="popup_box center">
			<a class="popup_close" @click.prevent="close">
				<i class="pi pi-times" style="font-size: 24px"></i>
			</a>
			<div class="tit_c">
				담당팀 배정<!--단계에 따라 담당팀 배정/조치자 지정-->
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
