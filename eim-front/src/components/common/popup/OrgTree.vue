<script>
import Tree from 'primevue/tree';
import Trees from '@/utils/TreeNode.js';

export default {
	components: {
		Tree,
	},
	props: {
		modelValue: {
			type: Array,
			required: true,
		},
	},
	data() {
		return {
			orgList: null,
			orgTreeData: [],
			selectedKeys: {},
			expandedKeys: { DKS: true },
		};
	},
	watch: {
		selectedKeys(v) {
			const arr = [];
			for (const id in v) {
				arr.push({
					orgId: id,
					orgNm: this.orgList.find((o) => o.orgId === id)?.orgNm,
				});
			}
			this.$emit('update:modelValue', arr);
			return arr;
		},
	},
	mounted() {
		this.init();
	},
	methods: {
		init() {
			this.getOrgTree();
		},
		getOrgTree() {
			const params = {};
			this.doPostJson('/common/getOrgTree.eim', params).then(
				(response) => {
					this.orgList = response.data.rtnData;
					this.setOrgs(this.orgList);
				},
				(error) => {
					console.log(error);
				},
			);
		},
		setOrgs(rawDataList) {
			let tree = new Trees('DKS', '동국제강');
			rawDataList.forEach((data) => {
				tree.insert(data.upOrgId, data.orgId, data.orgNm);
			});
			const arr = [tree.get()];
			arr[0].selectable = false;
			this.orgTreeData = arr;
		},
	},
};
</script>

<template>
	<Tree
		v-model:selectionKeys="selectedKeys"
		:value="orgTreeData"
		selection-mode="single"
		:filter="true"
		filter-mode="strict"
		:expanded-keys="expandedKeys"
		scroll-height="570px"
		style="width: 600px; height: 600px"
	/>

	<!--	<CustomModal ref="baseModal" :is-open="isOpen" @close="closePopup">-->
	<!--		<div class="tit_c">대상 등록</div>-->
	<!--		<div class="tree_wrap">-->
	<!--			<Tree-->
	<!--				selectionMode="checkbox"-->
	<!--				:value="orgTreeData"-->
	<!--				v-model:selectionKeys="selectedKeys"-->
	<!--				@nodeSelect="onNodeSelect"-->
	<!--				@nodeUnselect="onNodeUnselect"-->
	<!--			>-->
	<!--			</Tree>-->
	<!--		</div>-->
	<!--		<a class="btn_next_sm" @click="selectOrg">선택</a>-->
	<!--	</CustomModal>-->
</template>
